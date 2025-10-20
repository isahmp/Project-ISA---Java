package org.example;

public class Guitarra extends InstrumentoBase {
    public Guitarra() {
        super("Guitarra", "Rock");
    }

    @Override
    public void tocar() {
        System.out.println("🎸 Solando riffs potentes de rock com distorção!");
    }
}
