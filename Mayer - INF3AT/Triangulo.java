public class Triangulo extends Figura{
    private double base;
    private double altura;

    public Triangulo(double altura, double base, String cor) {
        super(cor);
        this.altura = altura;
        this.base = base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    public void area(){
        double area = ((base * altura) / 2);
        System.out.println("area do triangulo é: "+area);
    }

    public void exibir(){
        System.out.println("Triangulo");
        System.out.println("Cor: "+super.getCor()+" - ");
        System.out.println("altura: "+altura+" - ");
        System.out.println("altura: "+base+" - ");
        area();
    }
}