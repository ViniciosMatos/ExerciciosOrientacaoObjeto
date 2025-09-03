package exercicios;

public class Produto {
    private String nome;
    private Double valor;
    private int quantidade;

    public Produto(String novoNome, Double novoValor, int novaQuantidade) {
        this.nome = novoNome;
        this.valor = novoValor;
        this.quantidade = novaQuantidade;
    }

    public Double calcularTotal(){
        return valor * quantidade;
    }


    public static void main(String[] args) {
        Produto p = new Produto("Arroz", 9.99, 10);
        System.out.println(p.calcularTotal());
    }


}
