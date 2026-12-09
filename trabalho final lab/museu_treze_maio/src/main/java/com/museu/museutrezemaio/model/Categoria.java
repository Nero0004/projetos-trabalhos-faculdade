package com.museu.museutrezemaio.model;

public class Categoria extends EntidadeBase {
    private String nome;
    private String descricao;

    public Categoria() {}

    public Categoria(Integer id, String nome, String descricao) {
        super(id);
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    @Override
    public String toString() {
        return nome;
    }
}