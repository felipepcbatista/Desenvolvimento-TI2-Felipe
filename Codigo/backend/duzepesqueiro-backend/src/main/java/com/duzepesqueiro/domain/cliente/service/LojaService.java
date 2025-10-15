package com.duzepesqueiro.domain.cliente.service;

import com.duzepesqueiro.application.exception.BusinessException;
import com.duzepesqueiro.application.exception.ResourceNotFoundException;
import com.duzepesqueiro.domain.administrativo.model.ItemEstoque;
import com.duzepesqueiro.domain.administrativo.model.TipoProduto;
import com.duzepesqueiro.domain.administrativo.repository.ItemEstoqueRepository;
import com.duzepesqueiro.domain.aluguel.dto.RentalDTO;
import com.duzepesqueiro.domain.aluguel.model.Rental;
import com.duzepesqueiro.domain.aluguel.repository.RentalRepository;
import com.duzepesqueiro.domain.cliente.dto.AluguelVitrineDTO;
import com.duzepesqueiro.domain.cliente.dto.HorarioOcupadoDTO;
import com.duzepesqueiro.domain.cliente.dto.ProdutoVitrineDTO;
import com.duzepesqueiro.domain.cliente.dto.ReservaAluguelRequestDTO;
import com.duzepesqueiro.domain.cliente.model.Cliente;
import com.duzepesqueiro.domain.cliente.repository.ClienteRepository;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import jakarta.persistence.criteria.Predicate;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LojaService {

    private final ItemEstoqueRepository itemEstoqueRepository;
    private final RentalRepository rentalRepository;
    private final ClienteRepository clienteRepository;

    public LojaService(ItemEstoqueRepository itemEstoqueRepository,
            RentalRepository rentalRepository,
            ClienteRepository clienteRepository) {
        this.itemEstoqueRepository = itemEstoqueRepository;
        this.rentalRepository = rentalRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<ProdutoVitrineDTO> listarProdutosParaVenda(String nome, String categoria,
            BigDecimal minPrice, BigDecimal maxPrice) {

        Specification<ItemEstoque> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // produtos vendáveis ou ambos
            predicates.add(root.get("tipo").in(TipoProduto.VENDAVEL, TipoProduto.AMBOS));

            // filtro por nome (LIKE case insensitive)
            if (nome != null && !nome.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%"));
            }

            // filtro por categoria
            if (categoria != null && !categoria.isBlank()) {
                predicates.add(cb.equal(root.get("categoria"), categoria));
            }

            // faixa de preço
            if (minPrice != null && maxPrice != null) {
                predicates.add(cb.between(root.get("preco").get("venda"), minPrice, maxPrice));
            } else if (minPrice != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("preco").get("venda"), minPrice));
            } else if (maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("preco").get("venda"), maxPrice));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        List<ItemEstoque> itens = itemEstoqueRepository.findAll(spec);

        return itens.stream()
                .map(item -> new ProdutoVitrineDTO(
                        item.getId(),
                        item.getNome(),
                        item.getDescricao(),
                        item.getCategoria(),
                        item.getPreco() != null ? item.getPreco().getVenda() : BigDecimal.ZERO,
                        item.getEstoque() != null ? item.getEstoque().getQuantidadeAtual() : 0,
                        item.getImagemUrl()))
                .collect(Collectors.toList());
    }

    public List<AluguelVitrineDTO> listarEquipamentosParaAluguel(String nome, String categoria,
            BigDecimal minPrice, BigDecimal maxPrice) {

        Specification<ItemEstoque> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Apenas itens alugáveis ou ambos
            predicates.add(root.get("tipo").in(TipoProduto.ALUGAVEL, TipoProduto.AMBOS));

            // Filtro por nome (LIKE case insensitive)
            if (nome != null && !nome.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%"));
            }

            // Filtro por categoria
            if (categoria != null && !categoria.isBlank()) {
                predicates.add(cb.equal(root.get("categoria"), categoria));
            }

            // Faixa de preço (por hora)
            if (minPrice != null && maxPrice != null) {
                predicates.add(cb.between(root.get("preco").get("aluguelPorHora"), minPrice, maxPrice));
            } else if (minPrice != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("preco").get("aluguelPorHora"), minPrice));
            } else if (maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("preco").get("aluguelPorHora"), maxPrice));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        List<ItemEstoque> itens = itemEstoqueRepository.findAll(spec);

        return itens.stream()
                .map(item -> new AluguelVitrineDTO(
                        item.getId(),
                        item.getNome(),
                        item.getDescricao(),
                        item.getCategoria(),
                        item.getPreco() != null ? item.getPreco().getAluguelPorHora() : BigDecimal.ZERO,
                        item.getEstoque() != null ? item.getEstoque().getQuantidadeAtual() : 0,
                        item.getImagemUrl()))
                .collect(Collectors.toList());
    }

    public List<HorarioOcupadoDTO> verificarDisponibilidade(Long itemEstoqueId, LocalDate data) {
        // Fuso fixo e consistente para todo o backend
        ZoneId zone = ZoneId.of("America/Sao_Paulo");

        ZonedDateTime inicioDoDia = data.atStartOfDay(zone);
        ZonedDateTime fimDoDia = data.plusDays(1).atStartOfDay(zone);

        List<Rental> conflitos = rentalRepository.findAlugueisAtivosPorItemEData(
                itemEstoqueId, inicioDoDia, fimDoDia);

        return conflitos.stream()
                .map(r -> new HorarioOcupadoDTO(
                        r.getDataHoraInicio(),
                        r.getDataHoraDevolucaoPrevista()))
                .collect(Collectors.toList());
    }

    @Transactional
    public RentalDTO confirmarReserva(ReservaAluguelRequestDTO request, String emailUsuarioLogado) {
        // 1) Buscar cliente
        Cliente cliente = clienteRepository.findByEmail(emailUsuarioLogado)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado."));

        // 2) Buscar item
        ItemEstoque item = itemEstoqueRepository.findById(request.getItemEstoqueId())
                .orElseThrow(() -> new ResourceNotFoundException("Item de estoque não encontrado."));

        // Regras básicas do item
        if (item.getTipo() != TipoProduto.ALUGAVEL && item.getTipo() != TipoProduto.AMBOS) {
            throw new BusinessException("Este item não é alugável.");
        }
        if (item.getEstoque() == null || item.getEstoque().getQuantidadeAtual() == null ||
                item.getEstoque().getQuantidadeAtual() <= 0) {
            throw new BusinessException("Nenhuma unidade disponível para aluguel.");
        }

        // 3) Calcular intervalo
        ZonedDateTime inicio = request.getDataHoraInicio();
        ZonedDateTime fim = inicio.plusHours(request.getDuracaoEmHoras());

        if (!fim.isAfter(inicio)) {
            throw new BusinessException("Intervalo de reserva inválido.");
        }

        // 4) Verificação anticorrida: comparar conflitos x quantidade total
        int quantidadeTotal = item.getEstoque().getQuantidadeAtual();
        long quantidadeJaReservada = rentalRepository.countConflitosDeHorario(item.getId(), inicio, fim);

        if (quantidadeJaReservada >= quantidadeTotal) {
            throw new BusinessException("Desculpe, este horário acabou de ser reservado. Por favor, escolha outro.");
        }

        // 5) Criar Rental
        Rental rental = new Rental();
        rental.setCliente(cliente);
        rental.setItemEstoque(item);
        rental.setDataHoraInicio(inicio);
        rental.setDuracaoEmHoras(request.getDuracaoEmHoras());
        rental.setDataHoraDevolucaoPrevista(fim);

        BigDecimal precoHora = (item.getPreco() != null && item.getPreco().getAluguelPorHora() != null)
                ? item.getPreco().getAluguelPorHora()
                : BigDecimal.ZERO;
        BigDecimal custoTotal = precoHora.multiply(BigDecimal.valueOf(request.getDuracaoEmHoras()));
        rental.setCustoTotal(custoTotal);

        Rental salvo = rentalRepository.save(rental);

        // 6) Mapear para RentalDTO (campos principais para o front)
        return toRentalDTO(salvo);
    }

    private RentalDTO toRentalDTO(Rental r) {
        RentalDTO dto = new RentalDTO();
        dto.setId(r.getId());
        dto.setClienteId(r.getCliente() != null ? r.getCliente().getId() : null);
        dto.setClienteNome(r.getCliente() != null ? r.getCliente().getNome() : null);
        dto.setItemEstoqueId(r.getItemEstoque() != null ? r.getItemEstoque().getId() : null);
        dto.setItemNome(r.getItemEstoque() != null ? r.getItemEstoque().getNome() : null);
        dto.setDataHoraInicio(r.getDataHoraInicio());
        dto.setDataHoraDevolucaoPrevista(r.getDataHoraDevolucaoPrevista());
        dto.setDuracaoEmHoras(r.getDuracaoEmHoras());
        dto.setCustoTotal(r.getCustoTotal());
        // status será calculado pela regra do módulo de aluguel (se aplicável)
        return dto;
    }
}
