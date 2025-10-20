package org.example;

public class Onibus extends Veiculo {
    public Onibus(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void acelerar() {
        System.out.println("🚌 O ônibus acelera lentamente, transportando vários passageiros.");
    }

    @Override
    public void frear() {
        System.out.println("🚏 O ônibus faz uma parada segura no ponto.");
    }
}
