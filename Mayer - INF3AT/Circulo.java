public class Circulo extends Figura{
    private double raio;

    public Circulo(double raio, String cor) {
        super(cor);
        this.raio = raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void area(){
        double area = 3.14159 * (raio*raio);
        System.out.println("area do circulo é: "+area);
    }

    public void exibir(){
        System.out.println("Circulo");
        System.out.println("Cor: "+super.getCor()+" - ");
        System.out.println("raio: "+raio+" - ");
        area();
    }
}