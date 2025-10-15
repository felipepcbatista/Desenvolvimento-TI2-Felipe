package com.duzepesqueiro.domain.vendas.service;

import com.duzepesqueiro.application.exception.BusinessException;
import com.duzepesqueiro.application.exception.ResourceNotFoundException;
import com.duzepesqueiro.domain.administrativo.model.ItemEstoque;
import com.duzepesqueiro.domain.administrativo.repository.ItemEstoqueRepository;
import com.duzepesqueiro.domain.cliente.model.Cliente;
import com.duzepesqueiro.domain.cliente.repository.ClienteRepository;
import com.duzepesqueiro.domain.vendas.dto.CreateSaleRequest;
import com.duzepesqueiro.domain.vendas.dto.SaleDTO;
import com.duzepesqueiro.domain.vendas.dto.SaleItemDTO;
import com.duzepesqueiro.domain.vendas.model.MetodoPagamento;
import com.duzepesqueiro.domain.vendas.model.Sale;
import com.duzepesqueiro.domain.vendas.model.SaleItem;
import com.duzepesqueiro.domain.vendas.repository.SaleRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.duzepesqueiro.domain.administrativo.dto.DashboardKpiDTO;
import com.duzepesqueiro.domain.vendas.dto.TopProductDTO;
import com.duzepesqueiro.domain.vendas.repository.SaleItemRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import com.duzepesqueiro.domain.vendas.dto.CustomerSalesReportDTO;
import com.duzepesqueiro.domain.vendas.dto.CustomerSegmentDTO;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.text.NumberFormat;
import java.util.*;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final ItemEstoqueRepository itemEstoqueRepository;
    private final ClienteRepository clienteRepository;
    private final SaleItemRepository saleItemRepository;

    private static final BigDecimal VIP_THRESHOLD = new BigDecimal("1000.00"); // gasto no período ≥ VIP => VIP
    private static final long REGULAR_MIN_TRANSACTIONS = 2L; // > 1 compra no período => Regular

    public SaleService(SaleRepository saleRepository,
            ItemEstoqueRepository itemEstoqueRepository,
            ClienteRepository clienteRepository,
            SaleItemRepository saleItemRepository) {
        this.saleRepository = saleRepository;
        this.itemEstoqueRepository = itemEstoqueRepository;
        this.clienteRepository = clienteRepository;
        this.saleItemRepository = saleItemRepository;
    }

    @Transactional
    public SaleDTO registrarVenda(CreateSaleRequest request) {
        if (request.getItens() == null || request.getItens().isEmpty()) {
            throw new BusinessException("A venda deve conter ao menos um item.");
        }

        Sale venda = new Sale();
        venda.setDataHoraVenda(ZonedDateTime.now());

        // Metodo de pagamento
        try {
            MetodoPagamento mp = MetodoPagamento.valueOf(request.getMetodoPagamento().toUpperCase());
            venda.setMetodoPagamento(mp);
        } catch (Exception e) {
            throw new BusinessException(
                    "Método de pagamento inválido. Use: DINHEIRO, CARTAO_CREDITO, CARTAO_DEBITO, PIX.");
        }

        // Cliente (opcional)
        if (request.getClienteId() != null) {
            Cliente cliente = clienteRepository.findById(request.getClienteId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Cliente não encontrado: id=" + request.getClienteId()));
            venda.setCliente(cliente);
        }

        BigDecimal total = BigDecimal.ZERO;
        List<SaleItemDTO> itensResposta = new ArrayList<>();

        for (CreateSaleRequest.SaleItemRequest ir : request.getItens()) {
            ItemEstoque item = itemEstoqueRepository.findById(ir.getItemEstoqueId())
                    .orElseThrow(
                            () -> new ResourceNotFoundException("Produto não encontrado: id=" + ir.getItemEstoqueId()));

            int qtd = ir.getQuantidade() != null ? ir.getQuantidade() : 0;
            if (qtd <= 0) {
                throw new BusinessException("Quantidade inválida para o produto " + item.getNome());
            }

            Integer estoqueAtual = item.getEstoque() != null ? item.getEstoque().getQuantidadeAtual() : null;
            if (estoqueAtual == null || estoqueAtual < qtd) {
                throw new BusinessException("Estoque insuficiente para o produto " + item.getNome());
            }

            // preço no momento da venda
            BigDecimal precoUnit = (item.getPreco() != null && item.getPreco().getVenda() != null)
                    ? item.getPreco().getVenda()
                    : BigDecimal.ZERO;

            // decrementar estoque (atomicamente na transação)
            item.getEstoque().setQuantidadeAtual(estoqueAtual - qtd);
            itemEstoqueRepository.save(item);

            // criar SaleItem
            SaleItem si = new SaleItem();
            si.setItemEstoque(item);
            si.setQuantidade(qtd);
            si.setPrecoUnitario(precoUnit);
            venda.addItem(si);

            BigDecimal subtotal = precoUnit.multiply(BigDecimal.valueOf(qtd));
            total = total.add(subtotal);

            // montar DTO do item para resposta
            SaleItemDTO siDto = new SaleItemDTO();
            siDto.setItemEstoqueId(item.getId());
            siDto.setSku(item.getSku());
            siDto.setNomeProduto(item.getNome());
            siDto.setQuantidade(qtd);
            siDto.setPrecoUnitario(precoUnit);
            siDto.setSubtotal(subtotal);
            itensResposta.add(siDto);
        }

        venda.setValorTotal(total);

        Sale salva = saleRepository.save(venda);

        // Montar resposta
        SaleDTO resp = new SaleDTO();
        resp.setId(salva.getId());
        resp.setClienteId(salva.getCliente() != null ? salva.getCliente().getId() : null);
        resp.setClienteNome(salva.getCliente() != null ? salva.getCliente().getNome() : null);
        resp.setDataHoraVenda(salva.getDataHoraVenda());
        resp.setValorTotal(salva.getValorTotal());
        resp.setMetodoPagamento(salva.getMetodoPagamento().name());
        resp.setItens(itensResposta);

        return resp;
    }

    public List<DashboardKpiDTO> getSalesDashboardKpis(ZonedDateTime inicio, ZonedDateTime fim) {
        List<DashboardKpiDTO> list = new ArrayList<>();
        NumberFormat brl = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));

        var receitaTotal = saleRepository.findTotalRevenueBetween(inicio, fim);
        long transacoes = saleRepository.countByDataHoraVendaBetween(inicio, fim);

        String receitaFmt = brl.format(receitaTotal != null ? receitaTotal : java.math.BigDecimal.ZERO);
        list.add(new DashboardKpiDTO("Receita Total", receitaFmt, 0.0));

        String ticketMedioFmt;
        if (transacoes > 0 && receitaTotal != null) {
            ticketMedioFmt = brl.format(
                    receitaTotal.divide(java.math.BigDecimal.valueOf(transacoes), 2, java.math.RoundingMode.HALF_UP));
        } else {
            ticketMedioFmt = brl.format(java.math.BigDecimal.ZERO);
        }
        list.add(new DashboardKpiDTO("Ticket Médio", ticketMedioFmt, 0.0));

        return list;
    }

    // --------- Top produtos ---------
    public List<TopProductDTO> getTopSellingProducts(ZonedDateTime inicio, ZonedDateTime fim, int limit) {
        Pageable pageable = PageRequest.of(0, Math.max(1, limit));
        return saleItemRepository.findTopSellingProducts(inicio, fim, pageable);
    }

    public List<CustomerSegmentDTO> getCustomerAnalytics(java.time.ZonedDateTime inicio, java.time.ZonedDateTime fim) {
        List<CustomerSalesReportDTO> reports = saleRepository.getCustomerSalesReport(inicio, fim);

        Map<String, CustomerSegmentDTO> segments = new HashMap<>();
        segments.put("Clientes Novos", new CustomerSegmentDTO("Clientes Novos", 0L, BigDecimal.ZERO));
        segments.put("Clientes Regulares", new CustomerSegmentDTO("Clientes Regulares", 0L, BigDecimal.ZERO));
        segments.put("Clientes VIP", new CustomerSegmentDTO("Clientes VIP", 0L, BigDecimal.ZERO));

        for (CustomerSalesReportDTO r : reports) {
            String segment;
            if (r.getTotalGasto() != null && r.getTotalGasto().compareTo(VIP_THRESHOLD) >= 0) {
                segment = "Clientes VIP";
            } else if (r.getNumeroDeTransacoes() != null && r.getNumeroDeTransacoes() > REGULAR_MIN_TRANSACTIONS - 1) {
                segment = "Clientes Regulares";
            } else {
                segment = "Clientes Novos";
            }

            CustomerSegmentDTO agg = segments.get(segment);
            agg.setCustomerCount(agg.getCustomerCount() + 1);
            agg.setTotalRevenue(
                    agg.getTotalRevenue().add(r.getTotalGasto() != null ? r.getTotalGasto() : BigDecimal.ZERO));
        }

        return new ArrayList<>(segments.values());
    }
}
