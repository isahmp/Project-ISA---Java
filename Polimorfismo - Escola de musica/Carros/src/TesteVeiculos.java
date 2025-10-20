package org.example;

public class TesteVeiculos {
    public static void main(String[] args) {
        Veiculo carro = new Carro("Mustang", 2022);
        Veiculo moto = new Moto("Honda CB500", 2021);
        Veiculo onibus = new Onibus("Mercedes", 2018);

        carro.exibirInfo();
        carro.acelerar();
        carro.frear();

        System.out.println("------------------------------");

        moto.exibirInfo();
        moto.acelerar();
        moto.frear();

        System.out.println("------------------------------");

        onibus.exibirInfo();
        onibus.acelerar();
        onibus.frear();
    }
}
