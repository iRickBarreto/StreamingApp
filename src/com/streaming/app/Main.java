package com.streaming.app;

import com.streaming.usuario.*;
import com.streaming.conteudo.*;
import com.streaming.pagamento.*;
import com.streaming.avaliacao.*;
import com.streaming.recomendacao.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Iniciando aplicativo de streaming de áudio");

        // Criando usuários
        UsuarioGratuito usuarioGratuito = new UsuarioGratuito(1, "Ricardo", "ricardo@email.com", true);
        UsuarioPremium usuarioPremium = new UsuarioPremium(2, "Tamires", "tamires@email.com", 19.90);
        UsuarioFamilia usuarioFamilia = new UsuarioFamilia(3, "Inês", "ines@email.com", 4);

        // Criando artistas, narradores e apresentadores (pessoas reais)
        Artista artista = new Artista(4, "Freddie Mercury", "freddie@queen.com", "Rock");
        Narrador narrador = new Narrador(5, "Ozzy Osbourne", "ozzy.osbourne@email.com", "Narrador das Trevas");
        Apresentador apresentador = new Apresentador(6, "Igor 3K", "contato@flowpodcast.com", "Flow Podcast");

        // Exibindo informações dos usuários
        System.out.println("\n--- Informações dos Usuários ---");
        usuarioGratuito.exibirInfo();
        usuarioPremium.exibirInfo();
        usuarioFamilia.exibirInfo();
        artista.exibirInfo();
        narrador.exibirInfo();
        apresentador.exibirInfo();

        // Criando álbuns
        Album album1 = new Album("Greatest Hits", 1981);
        Album album2 = new Album("A Night at the Opera", 1975);

        // Criando conteúdos
        Musica musica = new Musica(1, "Bohemian Rhapsody", 6.0, artista, album2);
        Podcast podcast = new Podcast(2, "Flow Podcast", 180.0, apresentador, 600);
        Audiobook audiobook = new Audiobook(3, "História do Rock", 500.0, narrador, 25);

        // Adicionando músicas ao álbum2
        album2.addMusica("Love of My Life");
        album2.addMusica("You're My Best Friend");

        // Manipulando conteúdos
        System.out.println("\n--- Manipulação de Conteúdos ---");
        musica.tocar();
        podcast.ouvir();
        audiobook.ouvir();

        // Criando e manipulando playlists
        System.out.println("\n--- Playlists e Histórico ---");
        Playlist playlist = new Playlist(apresentador, 5);
        playlist.reproduzir();

        Historico historico = new Historico("Músicas de Rock ouvidas recentemente");
        historico.exibir();

        // Adicionando músicas ao álbum1
        album1.addMusica("We Will Rock You");
        album1.addMusica("Don’t Stop Me Now");

        // Exibindo informações dos álbuns
        System.out.println("\n--- Informações dos Álbuns ---");
        album1.exibirInfo();
        album2.exibirInfo();

        // Processando pagamentos e assinaturas
        System.out.println("\n--- Pagamentos e Assinaturas ---");
        Pagamento pagamento = new Pagamento("Cartão de Crédito", 19.90);
        pagamento.processar();

        Assinatura assinatura = new Assinatura();
        assinatura.setTipo("Premium");
        assinatura.setPreco(19.90);
        assinatura.exibir();

        // Avaliações e comentários
        System.out.println("\n--- Avaliações e Comentários ---");
        Avaliacao avaliacao = new Avaliacao("Clássico eterno do Rock!", 5);
        avaliacao.avaliar();

        Comentario comentario = new Comentario("Esse episódio do Flow foi incrível!", usuarioPremium);
        System.out.println("Comentário de " + comentario.getUsuario().getNome() + ": " + comentario.getTexto());

        // Gêneros e recomendações
        Genero genero = new Genero("Rock");
        System.out.println("Gênero criado: " + genero.getNome());
        Recomendacao recomendacao = new Recomendacao("Baseado no seu histórico de Rock");
        recomendacao.sugerir();

        // Demonstração de funcionalidades específicas
        System.out.println("\n--- Funcionalidades Específicas ---");
        usuarioPremium.baixar("Música: Bohemian Rhapsody");
        usuarioGratuito.ouvirAnuncio();
        usuarioFamilia.adicionarMembro();
        artista.publicarConteudo();
        narrador.narrar();
        apresentador.apresentar();

        System.out.println("\nAplicativo encerrado com sucesso!");
    }
}
