package com.mycompany.rangoja;

import com.mycompany.rangoja.dominio.ConfiguracoesPlataforma;
import com.mycompany.rangoja.dominio.ItemCardapio;
import com.mycompany.rangoja.dominio.Restaurante;
import com.mycompany.rangoja.pagamento.BancoDoValeFactory;
import com.mycompany.rangoja.pagamento.ResultadoPagamento;
import com.mycompany.rangoja.pagamento.ServicoPagamento;
import com.mycompany.rangoja.pedido.CriadorPedidoAplicativo;
import com.mycompany.rangoja.pedido.FormaRecebimento;
import com.mycompany.rangoja.pedido.GeradorIdPedido;
import com.mycompany.rangoja.pedido.Pedido;
import java.math.BigDecimal;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        ConfiguracoesPlataforma configuracoes = new ConfiguracoesPlataforma(
                new BigDecimal("0.10"), new BigDecimal("15.0"));
        GeradorIdPedido geradorId = GeradorIdPedido.getInstance();

        Restaurante restaurante = new Restaurante("Rango da Praça", "Rua XV de Novembro, Ibirama");
        ItemCardapio xisSalada = new ItemCardapio(
                "Xis-salada", "Pão, carne, queijo, alface e tomate",
                new BigDecimal("28.90"), "Lanche", 20);
        ItemCardapio suco = new ItemCardapio(
                "Suco natural", "Suco de laranja feito na hora",
                new BigDecimal("9.50"), "Bebida", 5);
        restaurante.cadastrarItem(xisSalada);
        restaurante.cadastrarItem(suco);

        CriadorPedidoAplicativo criador = new CriadorPedidoAplicativo(geradorId, configuracoes);
        Pedido pedido = criador.criarPedido(restaurante, FormaRecebimento.ENTREGA);
        pedido.adicionarItem(xisSalada, 2);
        pedido.adicionarItem(suco, 1);

        ServicoPagamento servicoPagamento = new ServicoPagamento();
        ResultadoPagamento resultado = servicoPagamento.pagar(pedido, new BancoDoValeFactory());

        System.out.println("=== Demonstração RangoJá — E1 ===");
        System.out.println("Restaurante: " + restaurante.getNome());
        System.out.println("Pedido: " + pedido.getId());
        System.out.println("Recebimento: " + pedido.getFormaRecebimento());
        pedido.getItens().forEach(item -> System.out.printf(
                "%dx %s — R$ %s cada%n", item.getQuantidade(), item.getItemCardapio().getNome(),
                item.getPrecoUnitario()));
        System.out.println("Subtotal: R$ " + pedido.calcularSubtotal());
        System.out.println("Taxa de serviço: R$ " + pedido.calcularTaxaServico());
        System.out.println("Total: R$ " + pedido.calcularTotal());
        System.out.println(resultado.getMensagem());
        resultado.getComprovante().ifPresent(System.out::println);
    }
}
