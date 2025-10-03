package com.streaming.conteudo;

public class Conteudo {
    protected int id;
    protected String titulo;
    protected double duracao;

    public Conteudo(int id, String titulo, double duracao) {
        this.id = id;
        this.titulo = titulo;
        this.duracao = duracao;
    }

    public void exibirInfo() {
        System.out.println("Conteúdo: " + titulo + " (ID: " + id + ", Duração: " + duracao + "min)");
    }
}
