package org.example;

public abstract class InstrumentoBase {
    private String nome;
    private String estiloMusical;

    public InstrumentoBase(String nome, String estiloMusical) {
        this.nome = nome;
        this.estiloMusical = estiloMusical;
    }

    public abstract void tocar();

    public void afinar() {
        System.out.println("🔧 Afinando o instrumento: " + nome);
    }

    public String getNome() {
        return nome;
    }

    public String getEstiloMusical() {
        return estiloMusical;
    }
}
