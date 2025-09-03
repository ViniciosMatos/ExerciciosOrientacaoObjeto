package exercicios;

public class Aluno {
    private String nome;
    private Double nota;

    public Boolean aprovado(Double nota){
        return nota >= 7;
    }

    public static void main(String[] args) {
        Aluno vinicios = new Aluno();
        System.out.println(vinicios.aprovado(6.9));
    }
}
