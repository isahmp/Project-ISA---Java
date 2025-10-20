package org.example;

public abstract class FormaGeometrica {
    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    public void mostrarInfo() {
        System.out.println("🔹 Essa é uma forma geométrica.");
    }
}
