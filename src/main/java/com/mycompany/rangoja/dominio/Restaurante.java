package com.mycompany.rangoja.dominio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Restaurante {
    private final String nome;
    private final String endereco;
    private final List<ItemCardapio> itensCardapio = new ArrayList<>();

    public Restaurante(String nome, String endereco) {
        this.nome = exigirTexto(nome, "nome");
        this.endereco = exigirTexto(endereco, "endereço");
    }

    public void cadastrarItem(ItemCardapio item) {
        itensCardapio.add(Objects.requireNonNull(item, "item"));
    }

    public boolean possuiItem(ItemCardapio item) {
        return itensCardapio.contains(item);
    }

    public List<ItemCardapio> getItensCardapio() {
        return Collections.unmodifiableList(itensCardapio);
    }

    private static String exigirTexto(String valor, String campo) {
        Objects.requireNonNull(valor, campo);
        if (valor.isBlank()) {
            throw new IllegalArgumentException("O campo " + campo + " não pode estar vazio.");
        }
        return valor;
    }

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
}
