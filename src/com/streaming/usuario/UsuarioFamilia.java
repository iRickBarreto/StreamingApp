package com.streaming.usuario;

public class UsuarioFamilia extends Usuario {
    private int numeroMembros;

    public UsuarioFamilia(int id, String nome, String email, int numeroMembros) {
        super(id, nome, email);
        this.numeroMembros = numeroMembros;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Usuário Família: " + nome + " | Membros: " + numeroMembros);
    }

    public void adicionarMembro() {
        numeroMembros++;
        System.out.println("Membro adicionado. Novo número de membros: " + numeroMembros);
    }
}
