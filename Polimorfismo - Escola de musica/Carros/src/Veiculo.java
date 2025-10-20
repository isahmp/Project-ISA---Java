package org.example;

public abstract class Veiculo {
    private String modelo;
    private int ano;

    public Veiculo(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    public abstract void acelerar();
    public abstract void frear();

    public void exibirInfo() {
        System.out.println("🚗 Modelo: " + modelo + " | Ano: " + ano);
    }
}
