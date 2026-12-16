package arraylist.list;

import java.util.ArrayList;
import java.util.List;

public class ColecaoList {
    public static void main(String[] args) {
        List<String> contas = new ArrayList<>();
        contas.add("001 - Conta Corrente");
        contas.add("002 - Conta Poupanca");
        contas.add("003 - Conta Salario");

        System.out.println("Primeira:"+ contas.get(0));
        System.out.println("Quantidade:"+ contas.size());

        boolean removeu = contas.remove("002 - Conta Poupanca"); 
        System.out.println("Removeu:" + removeu);
        System.out.println("Após remover:" + contas);
        
        System.out.println("Contem 003? " + contas.contains("003 - Conta Salario"));

    }
}

