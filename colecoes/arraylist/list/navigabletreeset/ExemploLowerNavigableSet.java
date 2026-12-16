package arraylist.list.navigabletreeset;

import java.util.NavigableSet;
import java.util.TreeSet;

public class ExemploLowerNavigableSet {
    public static void main(String[] args) {
        NavigableSet<String> contas = new TreeSet<>();

        contas.add("003 - Conta Salario");
        contas.add("001 - Conta Corrente");
        contas.add("002 - Conta Poupanca");

        System.out.println("Logo antes de '002 - Conta Poupanca' (lower): "
                + contas.lower("002 - Conta Poupanca"));

        System.out.println("Logo antes de '001 - Conta Corrente' (lower): "
                + contas.lower("001 - Conta Corrente"));
    }
}
