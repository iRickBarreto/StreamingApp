package com.streaming.conteudo;

import com.streaming.usuario.Apresentador;

public class Playlist {
    private Apresentador criadoPor;
    private int tamanhoEstimado;

    public Playlist(Apresentador criadoPor, int tamanhoEstimado) {
        this.criadoPor = criadoPor;
        this.tamanhoEstimado = tamanhoEstimado;
    }

    public void reproduzir() {
        System.out.println("Reproduzindo playlist criada por " + criadoPor.getNome() + " com tamanho estimado: " + tamanhoEstimado);
    }
}
