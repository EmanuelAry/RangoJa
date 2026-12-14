package com.mycompany.rangoja.pedido;

import com.mycompany.rangoja.dominio.ItemCardapio;
import java.math.BigDecimal;
import java.util.Objects;

public final class ItemPedido {
    private final ItemCardapio itemCardapio;
    private final int quantidade;
    private final BigDecimal precoUnitario;

    public ItemPedido(ItemCardapio itemCardapio, int quantidade) {
        this.itemCardapio = Objects.requireNonNull(itemCardapio, "item do cardápio");
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.quantidade = quantidade;
        this.precoUnitario = itemCardapio.getPreco();
    }

    public BigDecimal calcularSubtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public ItemCardapio getItemCardapio() { return itemCardapio; }
    public int getQuantidade() { return quantidade; }
    public BigDecimal getPrecoUnitario() { return precoUnitario; }
}
