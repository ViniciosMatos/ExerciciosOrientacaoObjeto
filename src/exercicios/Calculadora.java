package exercicios;

import com.sun.jdi.PathSearchingVirtualMachine;

public class Calculadora {

    public float somar(float num1, float num2){
        return num1 + num2;
    }
    public float subtrair(float num1, float num2){
        return num1 - num2;
    }
    public float multiplicar(float num1, float num2){
        return num1 * num2;
    }
    public String dividir(float num1, float num2){
        if (num2 == 0){
            return "nao é possivel dividir por 0";
        }else {
            return "" + num1/num2;
        }
    }

    public static void main(String[] args) {
        Calculadora numeros = new Calculadora();
        System.out.println(numeros.somar(1,2));
        System.out.println(numeros.subtrair(1,2));
        System.out.println(numeros.multiplicar(1,2));
        System.out.println(numeros.dividir(1,2));
        System.out.println(numeros.dividir(1,0));
    }
}
