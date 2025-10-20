package org.example;

public class PianoClassico extends InstrumentoBase {
    public PianoClassico() {
        super("Piano Clássico", "Erudito");
    }

    @Override
    public void tocar() {
        System.out.println("🎹 Tocando um prelúdio suave e elegante no piano clássico.");
    }
}
