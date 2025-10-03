package com.streaming.conteudo;

import java.util.ArrayList;
import java.util.List;

public class Album {
    private String titulo;
    private int ano;
    private List<String> musicas;

    public Album(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
        this.musicas = new ArrayList<>();
    }

    public void addMusica(String nomeMusica) {
        musicas.add(nomeMusica);
        System.out.println("Música adicionada ao álbum '" + titulo + "': " + nomeMusica);
    }

    public void exibirInfo() {
        System.out.println("Álbum: " + titulo + " (" + ano + ")");
        if (musicas.isEmpty()) {
            System.out.println("  Sem faixas.");
        } else {
            System.out.println("  Faixas:");
            for (String m : musicas) {
                System.out.println("   - " + m);
            }
        }
    }

    public String getTitulo() {
        return titulo;
    }
}
