package org.example;

public class Carro extends Veiculo {
    public Carro(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void acelerar() {
        System.out.println("🏎️ O carro acelera rapidamente nas ruas.");
    }

    @Override
    public void frear() {
        System.out.println("🛑 O carro reduz a velocidade de forma suave.");
    }
}
