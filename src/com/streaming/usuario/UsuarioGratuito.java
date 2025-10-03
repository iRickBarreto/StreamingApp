package com.streaming.usuario;

public class UsuarioGratuito extends Usuario {
    private boolean anuncio;

    public UsuarioGratuito(int id, String nome, String email, boolean anuncio) {
        super(id, nome, email);
        this.anuncio = anuncio;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Usuário Gratuito: " + nome + " | Anúncios: " + (anuncio ? "ativados" : "desativados"));
    }

    public void ouvirAnuncio() {
        if (anuncio) {
            System.out.println(nome + " está ouvindo um anúncio.");
        } else {
            System.out.println(nome + " não tem anúncios ativos.");
        }
    }
}
