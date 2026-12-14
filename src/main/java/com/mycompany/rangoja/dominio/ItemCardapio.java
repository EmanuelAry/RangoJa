package com.mycompany.rangoja.dominio;

import java.math.BigDecimal;
import java.util.Objects;

public final class ItemCardapio {
    private final String nome;
    private final String descricao;
    private BigDecimal preco;
    private final String categoria;
    private final int tempoPreparoMinutos;

    public ItemCardapio(String nome, String descricao, BigDecimal preco, String categoria, int tempoPreparoMinutos) {
        this.nome = exigirTexto(nome, "nome");
        this.descricao = exigirTexto(descricao, "descrição");
        atualizarPreco(preco);
        this.categoria = exigirTexto(categoria, "categoria");
        if (tempoPreparoMinutos < 0) {
            throw new IllegalArgumentException("O tempo de preparo não pode ser negativo.");
        }
        this.tempoPreparoMinutos = tempoPreparoMinutos;
    }

    private static String exigirTexto(String valor, String campo) {
        Objects.requireNonNull(valor, campo);
        if (valor.isBlank()) {
            throw new IllegalArgumentException("O campo " + campo + " não pode estar vazio.");
        }
        return valor;
    }

    public void atualizarPreco(BigDecimal novoPreco) {
        Objects.requireNonNull(novoPreco, "preço");
        if (novoPreco.signum() < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        this.preco = novoPreco;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public BigDecimal getPreco() { return preco; }
    public String getCategoria() { return categoria; }
    public int getTempoPreparoMinutos() { return tempoPreparoMinutos; }
}
