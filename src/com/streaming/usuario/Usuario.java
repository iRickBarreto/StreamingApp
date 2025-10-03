package com.streaming.usuario;

public class Usuario {
    protected int id;
    protected String nome;
    protected String email;

    public Usuario(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public void fazerLogin() {
        System.out.println(nome + " realizou login.");
    }

    public void ouvirConteudo() {
        System.out.println(nome + " está ouvindo conteúdo.");
    }

    public void exibirInfo() {
        System.out.println("Usuário: " + nome + " (ID: " + id + ", Email: " + email + ")");
    }

    public String getNome() {
        return nome;
    }
}
