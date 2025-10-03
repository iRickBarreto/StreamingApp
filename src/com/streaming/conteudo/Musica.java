package com.streaming.conteudo;

import com.streaming.usuario.Artista;

public class Musica extends Conteudo {
    private Artista artista;
    private Album album;

    public Musica(int id, String titulo, double duracao, Artista artista, Album album) {
        super(id, titulo, duracao);
        this.artista = artista;
        this.album = album;
    }

    public void tocar() {
        System.out.println("Tocando música: " + titulo + " - Artista: " + artista.getNome());
    }

    @Override
    public void exibirInfo() {
        System.out.println("Música: " + titulo + " | Artista: " + artista.getNome() + " | Álbum: " + (album != null ? album.getTitulo() : "N/A"));
    }
}
