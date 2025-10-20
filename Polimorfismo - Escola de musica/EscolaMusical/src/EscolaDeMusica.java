package org.example;

import java.util.ArrayList;
import java.util.List;

public class EscolaDeMusica {
    public static void main(String[] args) {
        List<InstrumentoBase> instrumentos = new ArrayList<>();

        instrumentos.add(new Guitarra());
        instrumentos.add(new PianoClassico());
        instrumentos.add(new TecladoEletrico());
        instrumentos.add(new FlautaDoce());

        System.out.println("🎼 Bem-vindo à Escola de Música Moderna!");
        System.out.println("=========================================
");

        for (InstrumentoBase instrumento : instrumentos) {
            System.out.println("🎵 Estilo: " + instrumento.getEstiloMusical());
            instrumento.afinar();
            instrumento.tocar();
            System.out.println("-----------------------------------------
");
        }

        System.out.println("✨ Apresentação finalizada. Obrigado por assistir!");
    }
}
