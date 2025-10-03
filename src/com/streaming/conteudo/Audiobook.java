package com.streaming.conteudo;

import com.streaming.usuario.Narrador;

public class Audiobook extends Conteudo {
    private Narrador autor;
    private int capitulos;

    public Audiobook(int id, String titulo, double duracao, Narrador autor, int capitulos) {
        super(id, titulo, duracao);
        this.autor = autor;
        this.capitulos = capitulos;
    }

    public void narrar() {
        System.out.println("Narrando audiobook: " + titulo + " | Narrador: " + autor.getNome());
    }

    public void ouvir() {
        narrar();
    }

    @Override
    public void exibirInfo() {
        System.out.println("Audiobook: " + titulo + " | Narrador: " + autor.getNome() + " | Capítulos: " + capitulos);
    }
}
