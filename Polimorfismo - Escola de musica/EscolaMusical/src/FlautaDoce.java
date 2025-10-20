package org.example;

public class FlautaDoce extends InstrumentoBase {
    public FlautaDoce() {
        super("Flauta Doce", "Clássico");
    }

    @Override
    public void tocar() {
        System.out.println("🎵 Tocando uma melodia calma e harmoniosa na flauta doce.");
    }
}
