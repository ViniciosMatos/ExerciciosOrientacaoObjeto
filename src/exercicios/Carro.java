package exercicios;

public class Carro {
    private String modelo;
    private int ano;
    private float velocidade;

    public Carro(String modelo, int ano, float velocidade){
        this.modelo = modelo;
        this.ano = ano;
        this.velocidade = velocidade;
    }

    public void acelerar(){
        velocidade += 10;
    }
    public void frear(){
        if (velocidade == 0){
            System.out.println("Carro parado");
        }else {
            velocidade -= 10;
        }
    }
    public void status(){
        System.out.println("Sua velocidade é: " + velocidade);
    }

    public static void main(String[] args) {
        Carro uno = new Carro("uno", 2007, 50);
        uno.frear();
        uno.frear();
        uno.status();
        uno.frear();

    }
}
