package org.example;

public class Moto extends Veiculo {
    public Moto(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public void acelerar() {
        System.out.println("🏍️ A moto acelera com agilidade e leveza.");
    }

    @Override
    public void frear() {
        System.out.println("🛑 A moto freia rapidamente.");
    }
}
