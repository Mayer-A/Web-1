public class Principal{
    public static void main(String[] args) {
        Figura quadrado = new Quadrado(4, 4, "laranja");
        Figura triangulo = new Triangulo(12, 5, "azul");
        Figura circulo = new Circulo(10.2, "verde");
        Figura retangulo = new Retangulo(32, 12, "rosa");

        quadrado.exibir();
        triangulo.exibir();
        circulo.exibir();
        retangulo.exibir();
    }
}