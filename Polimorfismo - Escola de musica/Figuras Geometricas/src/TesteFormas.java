package org.example;

public class TesteFormas {
    public static void main(String[] args) {
        FormaGeometrica circulo = new Circulo(5);
        FormaGeometrica retangulo = new Retangulo(4, 6);
        FormaGeometrica triangulo = new Triangulo(6, 3, 5, 4, 3);

        System.out.println("🟢 Círculo -> Área: " + circulo.calcularArea() + ", Perímetro: " + circulo.calcularPerimetro());
        System.out.println("🟦 Retângulo -> Área: " + retangulo.calcularArea() + ", Perímetro: " + retangulo.calcularPerimetro());
        System.out.println("🔺 Triângulo -> Área: " + triangulo.calcularArea() + ", Perímetro: " + triangulo.calcularPerimetro());
    }
}
