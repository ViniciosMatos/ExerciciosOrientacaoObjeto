package exercicios;

public class ContaBancaria {
    private int numero;
    private String titular;
    private Double saldo;

    public ContaBancaria(int numero, String titular, Double saldo){
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    public String depositar(Double valor){
        if (valor < 0){
            return "não pode depositar valores negativos.";
        }else{
            this.saldo += valor;
            return "valor adicionado";
        }
    }

    public String exibirSaldo(){
        return "Seu saldo é de: R$" + this.saldo;
    }
     public String sacar(Double valor){
        if (valor > saldo){
            return "Você não possui dinheiro suficiente.";
        }else if (valor < 0){
            return "não pode sacar um valor negativo";
        }else{
            saldo -= valor;
            return "bahh";
        }
     }

    public static void main(String[] args) {
        ContaBancaria contaVini = new ContaBancaria(1, "Vinicios", 1000.0);

        System.out.println(contaVini.exibirSaldo());
        contaVini.sacar(1000.0);
        System.out.println(contaVini.exibirSaldo());
    }

}
