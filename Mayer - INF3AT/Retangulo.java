public class Retangulo extends Figura{
    private double lado1;
    private double lado2;

    public Retangulo(double lado1, double lado2, String cor) {
        super(cor);
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    public void setLado1(double lado1) {
        this.lado1 = lado1;
    }

    public void setLado2(double lado2) {
        this.lado2 = lado2;
    }

    public double getLado1() {
        return lado1;
    }

    public double getLado2() {
        return lado2;
    }

    public void area(){
        double area = lado1 * lado2;
        System.out.println("area do retangulo é: "+area);
    }

    public void exibir(){
        System.out.println("Retangulo");
        System.out.println("Cor: "+super.getCor()+" - ");
        System.out.println("lado 1: "+lado1+" - ");
        System.out.println("lado 2: "+lado2+" - ");
        area();
    }
 
}