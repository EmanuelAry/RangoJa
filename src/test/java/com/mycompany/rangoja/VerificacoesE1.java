package com.mycompany.rangoja;

import com.mycompany.rangoja.dominio.ConfiguracoesPlataforma;
import com.mycompany.rangoja.dominio.ItemCardapio;
import com.mycompany.rangoja.dominio.Restaurante;
import com.mycompany.rangoja.pagamento.BancoDoValeFactory;
import com.mycompany.rangoja.pagamento.FabricaPagamento;
import com.mycompany.rangoja.pagamento.GeradorComprovante;
import com.mycompany.rangoja.pagamento.PagFacilFactory;
import com.mycompany.rangoja.pagamento.ProcessadorPagamento;
import com.mycompany.rangoja.pagamento.ResultadoPagamento;
import com.mycompany.rangoja.pagamento.ServicoPagamento;
import com.mycompany.rangoja.pagamento.ValidadorAntifraude;
import com.mycompany.rangoja.pedido.CriadorPedidoAplicativo;
import com.mycompany.rangoja.pedido.CriadorPedidoBalcao;
import com.mycompany.rangoja.pedido.CriadorPedidoTelefone;
import com.mycompany.rangoja.pedido.FormaRecebimento;
import com.mycompany.rangoja.pedido.GeradorIdPedido;
import com.mycompany.rangoja.pedido.Pedido;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public final class VerificacoesE1 {
    private static final ConfiguracoesPlataforma CONFIGURACOES = new ConfiguracoesPlataforma(
            new BigDecimal("0.10"), new BigDecimal("15.0"));

    private VerificacoesE1() {
    }

    public static void main(String[] args) throws Exception {
        if (!VerificacoesE1.class.desiredAssertionStatus()) {
            throw new IllegalStateException("Execute as verificações com as asserções habilitadas (-ea).");
        }
        verificarGeradorIdConcorrente();
        verificarPedidosETaxas();
        verificarPagamento();
        System.out.println("Todas as verificações da E1 passaram.");
    }

    private static void verificarGeradorIdConcorrente() throws Exception {
        GeradorIdPedido gerador = GeradorIdPedido.getInstance();
        Set<String> ids = ConcurrentHashMap.newKeySet();
        var executor = Executors.newFixedThreadPool(8);
        for (int thread = 0; thread < 8; thread++) {
            executor.submit(() -> {
                for (int i = 0; i < 100; i++) {
                    ids.add(gerador.gerarId());
                }
            });
        }
        executor.shutdown();
        assert executor.awaitTermination(10, TimeUnit.SECONDS);
        assert ids.size() == 800 : "IDs repetidos sob concorrência";
        assert ids.stream().allMatch(id -> id.matches("PED-[0-9]{6,}"));
    }

    private static void verificarPedidosETaxas() {
        Restaurante restaurante = new Restaurante("Restaurante A", "Ibirama");
        Restaurante outroRestaurante = new Restaurante("Restaurante B", "Ibirama");
        ItemCardapio itemAntigo = item("Prato", "10.00");
        ItemCardapio itemOutro = item("Outro", "7.00");
        restaurante.cadastrarItem(itemAntigo);
        outroRestaurante.cadastrarItem(itemOutro);

        CriadorPedidoAplicativo criadorApp = new CriadorPedidoAplicativo(
                GeradorIdPedido.getInstance(), CONFIGURACOES);
        Pedido pedidoApp = criadorApp.criarPedido(restaurante, FormaRecebimento.ENTREGA);
        pedidoApp.adicionarItem(itemAntigo, 2);
        assert pedidoApp.calcularSubtotal().compareTo(new BigDecimal("20.00")) == 0;
        assert pedidoApp.calcularTaxaServico().compareTo(new BigDecimal("2.00")) == 0;
        assert pedidoApp.calcularTotal().compareTo(new BigDecimal("22.00")) == 0;

        itemAntigo.atualizarPreco(new BigDecimal("12.00"));
        assert itemAntigo.getPreco().compareTo(new BigDecimal("12.00")) == 0;
        assert pedidoApp.getItens().get(0).getPrecoUnitario().compareTo(new BigDecimal("10.00")) == 0;
        assert pedidoApp.calcularTotal().compareTo(new BigDecimal("22.00")) == 0;
        esperarExcecao(IllegalArgumentException.class, () -> pedidoApp.adicionarItem(itemOutro, 1));
        esperarExcecao(IllegalArgumentException.class, () -> pedidoApp.adicionarItem(itemAntigo, 0));

        Pedido pedidoTelefone = new CriadorPedidoTelefone(GeradorIdPedido.getInstance(), CONFIGURACOES)
                .criarPedido(restaurante, FormaRecebimento.RETIRADA);
        pedidoTelefone.adicionarItem(itemAntigo, 2);
        assert pedidoTelefone.getTaxaCanal().compareTo(new BigDecimal("5.00")) == 0;
        assert pedidoTelefone.calcularTotal().compareTo(new BigDecimal("31.40")) == 0;

        Pedido pedidoBalcao = new CriadorPedidoBalcao(GeradorIdPedido.getInstance(), CONFIGURACOES)
                .criarPedido(restaurante, FormaRecebimento.RETIRADA);
        esperarExcecao(IllegalArgumentException.class,
                () -> new CriadorPedidoBalcao(GeradorIdPedido.getInstance(), CONFIGURACOES)
                        .criarPedido(restaurante, FormaRecebimento.ENTREGA));
        new CriadorPedidoAplicativo(GeradorIdPedido.getInstance(), CONFIGURACOES)
                .criarPedido(restaurante, FormaRecebimento.RETIRADA);
        new CriadorPedidoTelefone(GeradorIdPedido.getInstance(), CONFIGURACOES)
                .criarPedido(restaurante, FormaRecebimento.ENTREGA);
        assert pedidoBalcao.getFormaRecebimento() == FormaRecebimento.RETIRADA;
    }

    private static void verificarPagamento() {
        Restaurante restaurante = new Restaurante("Restaurante", "Ibirama");
        ItemCardapio produto = item("Produto", "10.00");
        restaurante.cadastrarItem(produto);
        Pedido pedido = new CriadorPedidoAplicativo(GeradorIdPedido.getInstance(), CONFIGURACOES)
                .criarPedido(restaurante, FormaRecebimento.ENTREGA);
        pedido.adicionarItem(produto, 1);

        ServicoPagamento servico = new ServicoPagamento();
        for (FabricaPagamento fabrica : List.of(new PagFacilFactory(), new BancoDoValeFactory())) {
            ResultadoPagamento resultado = servico.pagar(pedido, fabrica);
            assert resultado.isAprovado();
            assert resultado.getComprovante().isPresent();
        }

        List<String> eventos = new java.util.ArrayList<>();
        FabricaPagamento fraudeReprovada = fabrica(eventos, false, true);
        ResultadoPagamento recusadoNaFraude = servico.pagar(pedido, fraudeReprovada);
        assert !recusadoNaFraude.isAprovado();
        assert recusadoNaFraude.getComprovante().isEmpty();
        assert eventos.equals(List.of("antifraude")) : eventos;

        eventos.clear();
        FabricaPagamento pagamentoRecusado = fabrica(eventos, true, false);
        ResultadoPagamento recusadoNoProcessamento = servico.pagar(pedido, pagamentoRecusado);
        assert !recusadoNoProcessamento.isAprovado();
        assert recusadoNoProcessamento.getComprovante().isEmpty();
        assert eventos.equals(List.of("antifraude", "pagamento")) : eventos;

        eventos.clear();
        servico.pagar(pedido, fabrica(eventos, true, true));
        assert eventos.equals(List.of("antifraude", "pagamento", "comprovante")) : eventos;
    }

    private static FabricaPagamento fabrica(List<String> eventos, boolean fraudeAprovada,
                                             boolean pagamentoAprovado) {
        return new FabricaPagamento() {
            @Override
            public ProcessadorPagamento criarProcessador() {
                return pedido -> {
                    eventos.add("pagamento");
                    return pagamentoAprovado;
                };
            }

            @Override
            public GeradorComprovante criarGeradorComprovante() {
                return pedido -> {
                    eventos.add("comprovante");
                    return "Comprovante " + pedido.getId();
                };
            }

            @Override
            public ValidadorAntifraude criarValidadorAntifraude() {
                return pedido -> {
                    eventos.add("antifraude");
                    return fraudeAprovada;
                };
            }
        };
    }

    private static ItemCardapio item(String nome, String preco) {
        return new ItemCardapio(nome, "Descrição de " + nome, new BigDecimal(preco), "Prato", 10);
    }

    private static void esperarExcecao(Class<? extends Throwable> tipo, Runnable acao) {
        try {
            acao.run();
            throw new AssertionError("Esperava a exceção " + tipo.getSimpleName());
        } catch (Throwable erro) {
            if (erro instanceof AssertionError) {
                throw erro;
            }
            assert tipo.isInstance(erro) : "Exceção inesperada: " + erro;
        }
    }
}
