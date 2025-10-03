package com.streaming.usuario;

public class Artista extends Usuario {
    private String generoMusical;

    public Artista(int id, String nome, String email, String generoMusical) {
        super(id, nome, email);
        this.generoMusical = generoMusical;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Artista: " + nome + " | Gênero: " + generoMusical);
    }

    public void publicarConteudo() {
        System.out.println("Artista " + nome + " publicou novo conteúdo.");
    }
}
