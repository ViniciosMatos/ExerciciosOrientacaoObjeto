package exercicios;

public class Livro{
    private String titulo;
    private String autor;
    private Boolean disponivel;

    public Livro(String titulo, String autor, Boolean disponivel){
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = disponivel;
    }

    public String emprestar() {
        if (disponivel) {
            disponivel = false;
            return "Empréstimo concedido";
        } else {
            return "Livro foi alugado por outro cliente";
        }
    }

    public String devolver(){
        if (!disponivel){
            disponivel = true;
            return "livro devolvido";
        }else{
            return "este livro ainda não foi emprestado ";
        }
    }

    public static void main(String[] args) {
        Livro livro1 = new Livro("Diário de um Banana", "Jeff Kinney", true);
        System.out.println(livro1.devolver());
        System.out.println(livro1.emprestar());
        System.out.println(livro1.devolver());
    }
}
