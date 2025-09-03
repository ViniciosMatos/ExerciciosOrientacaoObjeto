package exercicios;

public class Elevador {
    private int andarAtual;
    private int totalAndares;
    private int capacidade;
    private int pessoas;
    private boolean dentro;

    public Elevador(int andarAtual, int totalAndares, int capacidade, int pessoas){
        this.andarAtual = andarAtual;
        this.totalAndares = totalAndares;
        this.capacidade = capacidade;
        this.pessoas = pessoas;
    }

    public String entrar(){
        if (pessoas < capacidade){
            return "Entrou no elevador";
        }else{
            return "elevador cheio, impossivel entrar";
        }
    }
    public String sair(){
        return "Saiu do elevador";
    }
    public String subir(){
        if (andarAtual < totalAndares){
            andarAtual += 1;
            return "subindo para o andar: " + andarAtual;
        }else{
            return "Você está no último andar";
        }
    }
    public String descer(){
        if (andarAtual > 1){
            andarAtual -= 1;
            return "Descendo para o andar: " + andarAtual;
        }else{
            return "Você está no térreo";
        }
    }

    public static void main(String[] args) {
        Elevador elevadorUlbra = new Elevador(1, 3, 5, 2);
        System.out.println(elevadorUlbra.entrar());
        System.out.println(elevadorUlbra.descer());
        System.out.println(elevadorUlbra.subir());
        System.out.println(elevadorUlbra.subir());
        System.out.println(elevadorUlbra.subir());
        System.out.println(elevadorUlbra.sair());


        Elevador outroElevador = new Elevador(1,1,5,5);
        System.out.println(outroElevador.entrar());
    }
}
