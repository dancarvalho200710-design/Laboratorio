package arraylist.list.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ExemploSorting {
    public static void main(String[] args) {
        List<String> contas = new ArrayList<>();
        contas.add("003 - Conta Salario");
        contas.add("001 - Conta Corrente");
        contas.add("002 - Conta Poupanca");

        System.out.println("Original: " + contas);

        Collections.sort(contas);
        System.out.println("Ordem natural: " + contas);

        contas.sort(Comparator.reverseOrder());
        System.out.println("Ordem reversa: " + contas);

        List<String> codigos = new ArrayList<>();
        codigos.add("10 - Conta");
        codigos.add("2 - Conta");
        codigos.add("1 - Conta");

        Collections.sort(codigos);
        System.out.println("Ordenacao de String: " + codigos);
    }
}
