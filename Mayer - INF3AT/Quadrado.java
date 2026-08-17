public class Quadrado extends Retangulo{

    public Quadrado(double lado1, double lado2, String cor) {
        super(lado1, lado2, cor);
    }
    
    public void area(){
        double area = super.getLado1() * super.getLado1();
        System.out.println("area do quadrado é: "+area);
    }

    public void exibir(){
        System.out.println("Quadrado");
        System.out.println("Cor: "+super.getCor()+" - ");
        System.out.println("lado: "+super.getLado1()+" - ");
        area();
    }
}