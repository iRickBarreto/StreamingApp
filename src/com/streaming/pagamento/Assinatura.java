package com.streaming.pagamento;

public class Assinatura {
    private String tipo;
    private double preco;

    public Assinatura() {
        this.tipo = "Basica";
        this.preco = 0.0;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void renovar() {
        System.out.println("Renovando assinatura: " + tipo + " por R$ " + preco);
    }

    public void exibir() {
        System.out.println("Assinatura: " + tipo + " | Preço: R$ " + preco);
    }
}
