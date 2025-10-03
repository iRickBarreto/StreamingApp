package com.streaming.conteudo;

import com.streaming.usuario.Apresentador;

public class Podcast extends Conteudo {
    private Apresentador apresentador;
    private int episodios;

    public Podcast(int id, String titulo, double duracao, Apresentador apresentador, int episodios) {
        super(id, titulo, duracao);
        this.apresentador = apresentador;
        this.episodios = episodios;
    }

    public void reproduzir() {
        System.out.println("Reproduzindo podcast: " + titulo + " | Apresentador: " + apresentador.getNome());
    }

    public void ouvir() {
        reproduzir();
    }

    @Override
    public void exibirInfo() {
        System.out.println("Podcast: " + titulo + " | Apresentador: " + apresentador.getNome() + " | Episódios: " + episodios);
    }
}
