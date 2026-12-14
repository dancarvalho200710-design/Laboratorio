package arraylist.list.hashset;

import java.util.HashSet;
import java.util.Set;

public class ExemploHashSet {
    public static void main(String[] args) {
        Set<String> contas = new HashSet<>();

        contas.add("001 - Conta Corrente");
        contas.add("002 - Conta Poupanca");
        contas.add("002 - Conta Poupanca");
        contas.add("001 - Conta Corrente");
        contas.add("003 - Conta Salario");

        System.out.println("Quantidade de itens: " + contas.size()); 
        System.out.println("Itens no HashSet: " + contas);
    }
}
