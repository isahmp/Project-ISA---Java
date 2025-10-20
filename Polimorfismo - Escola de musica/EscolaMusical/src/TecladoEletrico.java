package org.example;

public class TecladoEletrico extends InstrumentoBase {
    public TecladoEletrico() {
        super("Teclado Elétrico", "Pop");
    }

    @Override
    public void tocar() {
        System.out.println("🎶 Criando batidas eletrônicas e acordes modernos no teclado elétrico!");
    }
}
