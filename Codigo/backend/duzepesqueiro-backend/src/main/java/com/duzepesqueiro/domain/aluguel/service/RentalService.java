package com.duzepesqueiro.domain.aluguel.service;

import com.duzepesqueiro.application.exception.BusinessException;
import com.duzepesqueiro.application.exception.ResourceNotFoundException;
import com.duzepesqueiro.domain.aluguel.dto.CreateRentalRequest;
import com.duzepesqueiro.domain.aluguel.dto.FinalizarRentalRequest;
import com.duzepesqueiro.domain.aluguel.dto.RentalDTO;
import com.duzepesqueiro.domain.aluguel.model.CondicaoDevolucao;
import com.duzepesqueiro.domain.aluguel.model.Rental;
import com.duzepesqueiro.domain.aluguel.repository.RentalRepository;
import com.duzepesqueiro.domain.administrativo.model.ItemEstoque;
import com.duzepesqueiro.domain.administrativo.model.StatusItemEstoque;
import com.duzepesqueiro.domain.administrativo.model.TipoProduto;
import com.duzepesqueiro.domain.administrativo.repository.ItemEstoqueRepository;
import com.duzepesqueiro.domain.cliente.model.Cliente;
import com.duzepesqueiro.domain.cliente.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import com.duzepesqueiro.domain.administrativo.dto.DashboardKpiDTO;
import com.duzepesqueiro.domain.aluguel.dto.TimelineRentalDTO;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import java.time.Duration;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final ItemEstoqueRepository itemEstoqueRepository;
    private final ClienteRepository clienteRepository;

    public RentalService(RentalRepository rentalRepository,
            ItemEstoqueRepository itemEstoqueRepository,
            ClienteRepository clienteRepository) {
        this.rentalRepository = rentalRepository;
        this.itemEstoqueRepository = itemEstoqueRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<TimelineRentalDTO> getTimelineDeAlugueis() {
        List<Rental> alugueisAtivos = rentalRepository.findAlugueisNaoFinalizados();
        List<TimelineRentalDTO> resultado = new java.util.ArrayList<>();

        for (Rental rental : alugueisAtivos) {
            String status = calcularStatus(rental);

            // cálculo do progresso
            int progresso = 0;
            if (rental.getDataHoraInicio() != null && rental.getDataHoraDevolucaoPrevista() != null) {
                Duration total = Duration.between(rental.getDataHoraInicio(), rental.getDataHoraDevolucaoPrevista());
                Duration decorrido = Duration.between(rental.getDataHoraInicio(), ZonedDateTime.now());
                if (!total.isZero() && !total.isNegative()) {
                    double percentual = (double) decorrido.toMillis() / (double) total.toMillis() * 100.0;
                    progresso = (int) Math.min(Math.max(percentual, 0), 100);
                }
            }

            TimelineRentalDTO dto = new TimelineRentalDTO();
            dto.setId(rental.getId());
            dto.setNomeEquipamento(rental.getItemEstoque() != null ? rental.getItemEstoque().getNome() : "—");
            dto.setNomeCliente(rental.getCliente() != null ? rental.getCliente().getNome() : "—");
            dto.setDataHoraInicio(rental.getDataHoraInicio());
            dto.setDataHoraDevolucaoPrevista(rental.getDataHoraDevolucaoPrevista());
            dto.setStatus(status);
            dto.setProgresso(progresso);

            resultado.add(dto);
        }

        return resultado;
    }

    public List<DashboardKpiDTO> getDashboardKpis() {
        List<DashboardKpiDTO> list = new ArrayList<>();

        long totalAlugaveis = itemEstoqueRepository.countByTipoIn(
                Arrays.asList(TipoProduto.ALUGAVEL, TipoProduto.AMBOS));

        long emUso = rentalRepository.countByDataHoraDevolucaoRealIsNull();
        long atrasados = rentalRepository.countAtrasados(ZonedDateTime.now());

        // Utilização atual (%)
        String utilizacaoAtualFmt;
        if (totalAlugaveis == 0) {
            utilizacaoAtualFmt = "0%";
        } else {
            double perc = (double) emUso / (double) totalAlugaveis * 100.0;
            utilizacaoAtualFmt = String.format("%.0f%%", Math.floor(perc + 0.5)); // arredonda p/ inteiro
        }

        long disponiveis = Math.max(0, totalAlugaveis - emUso);

        list.add(new DashboardKpiDTO("Utilização Atual", utilizacaoAtualFmt, 0.0));
        list.add(new DashboardKpiDTO("Itens Atrasados", String.valueOf(atrasados), 0.0));
        list.add(new DashboardKpiDTO("Equipamentos Disponíveis", String.valueOf(disponiveis), 0.0));

        return list;
    }

    public String calcularStatus(Rental rental) {
        if (rental.getDataHoraDevolucaoReal() != null) {
            return "Devolvido";
        }
        ZonedDateTime agora = ZonedDateTime.now();
        if (rental.getDataHoraDevolucaoPrevista() != null && agora.isAfter(rental.getDataHoraDevolucaoPrevista())) {
            return "Atrasado";
        }
        return "Em andamento";
    }

    public List<RentalDTO> getHistorico(String statusFiltro) {
        List<Rental> alugueis = rentalRepository.findAll();

        return alugueis.stream()
                .map(r -> {
                    String status = calcularStatus(r);
                    RentalDTO dto = RentalDTO.fromEntity(r);
                    dto.setStatus(status);
                    return dto;
                })
                .filter(dto -> statusFiltro == null || statusFiltro.isBlank()
                        || dto.getStatus().equalsIgnoreCase(statusFiltro))
                .collect(Collectors.toList());
    }

    public RentalDTO iniciarAluguel(CreateRentalRequest request) {
        ItemEstoque item = itemEstoqueRepository.findById(request.getItemEstoqueId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Item de estoque não encontrado: id=" + request.getItemEstoqueId()));

        if (!(item.getTipo() == TipoProduto.ALUGAVEL || item.getTipo() == TipoProduto.AMBOS)) {
            throw new BusinessException("Este item não está habilitado para aluguel.");
        }
        if (item.getStatus() != StatusItemEstoque.DISPONIVEL) {
            throw new BusinessException("Item indisponível para aluguel no momento.");
        }

        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Cliente não encontrado: id=" + request.getClienteId()));

        Rental r = new Rental();
        r.setItemEstoque(item);
        r.setCliente(cliente);
        r.setDataHoraInicio(ZonedDateTime.now());
        r.setDuracaoEmHoras(request.getDuracaoEmHoras());

        ZonedDateTime prevista = r.getDataHoraInicio().plusHours(
                request.getDuracaoEmHoras() != null ? request.getDuracaoEmHoras() : 0);
        r.setDataHoraDevolucaoPrevista(prevista);

        BigDecimal precoHora = (item.getPreco() != null && item.getPreco().getAluguelPorHora() != null)
                ? item.getPreco().getAluguelPorHora()
                : BigDecimal.ZERO;
        BigDecimal custo = precoHora.multiply(BigDecimal.valueOf(
                r.getDuracaoEmHoras() != null ? r.getDuracaoEmHoras() : 0));
        r.setCustoTotal(custo);

        item.setStatus(StatusItemEstoque.INDISPONIVEL);
        itemEstoqueRepository.save(item);

        Rental salvo = rentalRepository.save(r);
        RentalDTO dto = RentalDTO.fromEntity(salvo);
        dto.setStatus(calcularStatus(salvo)); // <- NOVO (qualidade de resposta)
        return dto;
    }

    public RentalDTO finalizarAluguel(Long id, FinalizarRentalRequest request) {
        Rental r = rentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aluguel não encontrado: id=" + id));

        if (r.getDataHoraDevolucaoReal() != null) {
            throw new BusinessException("Este aluguel já foi finalizado.");
        }

        r.setDataHoraDevolucaoReal(ZonedDateTime.now());

        if (request.getCondicaoDevolucao() != null) {
            try {
                CondicaoDevolucao c = CondicaoDevolucao.valueOf(request.getCondicaoDevolucao().toUpperCase());
                r.setCondicaoDevolucao(c);
            } catch (IllegalArgumentException e) {
                throw new BusinessException("Condição de devolução inválida. Use: EXCELENTE, BOM, DANIFICADO.");
            }
        }

        ItemEstoque item = r.getItemEstoque();
        item.setStatus(StatusItemEstoque.DISPONIVEL);
        itemEstoqueRepository.save(item);

        Rental atualizado = rentalRepository.save(r);
        RentalDTO dto = RentalDTO.fromEntity(atualizado);
        dto.setStatus(calcularStatus(atualizado)); // <- NOVO (qualidade de resposta)
        return dto;
    }

}
