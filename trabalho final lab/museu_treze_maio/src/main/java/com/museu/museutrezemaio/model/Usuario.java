package com.museu.museutrezemaio.model;

public class Usuario extends EntidadeBase {
    private String nome;
    private String email;
    private String senha;
    private String perfil;
    private boolean ativo;

    public Usuario() {}

    public Usuario(Integer id, String nome, String email, String senha, String perfil, boolean ativo) {
        super(id);
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
        this.ativo = ativo;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    @Override
    public String toString() {
        return nome;
    }
}
