package com.duzepesqueiro.domain.cliente.service;

import com.duzepesqueiro.domain.aluguel.model.Rental;
import com.duzepesqueiro.domain.aluguel.repository.RentalRepository;
import com.duzepesqueiro.domain.aluguel.service.RentalService;
import com.duzepesqueiro.domain.cliente.dto.MeuAluguelDTO;
import com.duzepesqueiro.domain.cliente.dto.MinhaCompraDTO;
import com.duzepesqueiro.domain.cliente.dto.MinhaInscricaoDTO;
import com.duzepesqueiro.domain.cliente.model.Cliente;
import com.duzepesqueiro.domain.cliente.repository.ClienteRepository;
import com.duzepesqueiro.domain.evento.model.EventoInscricaoModel;
import com.duzepesqueiro.domain.evento.repository.EventoInscricaoRepository;
import com.duzepesqueiro.domain.vendas.model.Sale;
import com.duzepesqueiro.domain.vendas.model.SaleItem;
import com.duzepesqueiro.domain.vendas.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AccountService {

    private final ClienteRepository clienteRepository;
    private final EventoInscricaoRepository eventoInscricaoRepository;
    private final RentalRepository rentalRepository;
    private final SaleRepository saleRepository;
    private final RentalService rentalService;

    public AccountService(ClienteRepository clienteRepository,
            EventoInscricaoRepository eventoInscricaoRepository,
            RentalRepository rentalRepository,
            SaleRepository saleRepository,
            RentalService rentalService) {
        this.clienteRepository = clienteRepository;
        this.eventoInscricaoRepository = eventoInscricaoRepository;
        this.rentalRepository = rentalRepository;
        this.saleRepository = saleRepository;
        this.rentalService = rentalService;
    }

    public List<MinhaInscricaoDTO> getMinhasInscricoes(String emailUsuario) {
        Optional<Cliente> opt = clienteRepository.findByEmail(emailUsuario);
        if (opt.isEmpty())
            return Collections.emptyList();
        Long clienteId = opt.get().getId();

        List<EventoInscricaoModel> inscricoes = eventoInscricaoRepository
                .findByClienteIdOrderByEventoDataHoraInicioDesc(clienteId);

        return inscricoes.stream()
                .map(insc -> new MinhaInscricaoDTO(
                        insc.getEvento().getNome(),
                        insc.getEvento().getDataHoraInicio(),
                        insc.getEvento().getStatus().name() // ou map para label amigável
                ))
                .collect(Collectors.toList());
    }

    public List<MeuAluguelDTO> getMeusAlugueis(String emailUsuario) {
        Optional<Cliente> opt = clienteRepository.findByEmail(emailUsuario);
        if (opt.isEmpty())
            return Collections.emptyList();
        Long clienteId = opt.get().getId();

        List<Rental> alugueis = rentalRepository.findByClienteIdOrderByDataHoraInicioDesc(clienteId);

        return alugueis.stream()
                .map(r -> new MeuAluguelDTO(
                        r.getItemEstoque() != null ? r.getItemEstoque().getNome() : null,
                        r.getDataHoraInicio(),
                        r.getDuracaoEmHoras(),
                        rentalService.calcularStatus(r)))
                .collect(Collectors.toList());
    }

    public List<MinhaCompraDTO> getMinhasCompras(String emailUsuario) {
        Optional<Cliente> opt = clienteRepository.findByEmail(emailUsuario);
        if (opt.isEmpty())
            return Collections.emptyList();
        Long clienteId = opt.get().getId();

        List<Sale> vendas = saleRepository.findByClienteIdOrderByDataHoraVendaDesc(clienteId);

        return vendas.stream()
                .map(v -> new MinhaCompraDTO(
                        v.getId(),
                        v.getDataHoraVenda(),
                        v.getValorTotal(),
                        v.getItens() == null ? Collections.emptyList()
                                : v.getItens().stream()
                                        .map(SaleItem::getItemEstoque)
                                        .map(item -> item != null ? item.getNome() : "Item")
                                        .collect(Collectors.toList())))
                .collect(Collectors.toList());
    }
}
