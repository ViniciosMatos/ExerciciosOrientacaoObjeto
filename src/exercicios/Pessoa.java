package exercicios;

public class Pessoa {
    private String nome;
    private int idade;

    public Pessoa(String novoNome, int novaIdade){
        this.nome = novoNome;
        this.idade = novaIdade;
    }

    public void apresentacao(){
        System.out.println("Olá, meu nome é " + nome + " e tenho " + idade + " anos");
    }

    public static void main(String[] args) {
        Pessoa p = new Pessoa("Vinicios", 18);

    }
}
