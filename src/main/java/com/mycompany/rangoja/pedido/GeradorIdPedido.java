package com.mycompany.rangoja.pedido;

import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

public final class GeradorIdPedido {
    private static final GeradorIdPedido INSTANCIA = new GeradorIdPedido();
    private final AtomicLong contador = new AtomicLong();

    private GeradorIdPedido() {
    }

    public static GeradorIdPedido getInstance() {
        return INSTANCIA;
    }

    public String gerarId() {
        return String.format(Locale.ROOT, "PED-%06d", contador.incrementAndGet());
    }
}
