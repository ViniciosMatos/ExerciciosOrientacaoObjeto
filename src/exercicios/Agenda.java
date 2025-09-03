package exercicios;

import java.util.ArrayList;

public class Agenda {
    public static void main(String[] args) {
        ArrayList<Contato> agenda = new ArrayList<>();

        agenda.add(new Contato("Lucas", 8));
        agenda.add(new Contato("Vinicios", 994898982));
        System.out.println(agenda);
        for(Contato i : agenda){
            System.out.println(i);
        }
    }
}
