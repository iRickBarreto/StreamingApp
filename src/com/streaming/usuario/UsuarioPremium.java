package com.streaming.usuario;

public class UsuarioPremium extends Usuario {
    private double valorMensal;

    public UsuarioPremium(int id, String nome, String email, double valorMensal) {
        super(id, nome, email);
        this.valorMensal = valorMensal;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Usuário Premium: " + nome + " | Mensalidade: R$ " + valorMensal);
    }

    public void baixar(String item) {
        System.out.println(nome + " baixou: " + item);
    }
}
