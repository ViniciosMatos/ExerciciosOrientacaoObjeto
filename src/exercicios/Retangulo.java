package exercicios;

public class Retangulo {
    private float altura;
    private float largura;

    public Retangulo(float altura, float largura){
        this.altura = altura;
        this.largura = largura;
    }

    public float calcularArea(){
        return altura * largura;
    }
    public float calcularPerimetro(){
        return (altura * 2) + (largura * 2);
    }

    public static void main(String[] args) {
        Retangulo r = new Retangulo(20f , 2f);
        System.out.println(r.calcularArea());
        System.out.println(r.calcularPerimetro());
    }
}
