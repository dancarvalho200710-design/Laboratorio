package arraylist.list.navigabletreeset;

import java.util.NavigableSet;
import java.util.TreeSet;

public class ExemploNavigableTreeSet {
 
    public static void main(String[] args) {
        NavigableSet<String> contas = new TreeSet<>();

        contas.add("003 - Conta Salario");
        contas.add("001 - Conta Corrente");
        contas.add("002 - Conta Poupanca");
        contas.add("001 - Conta Corrente");

        System.out.println("Ordenado e sem duplicata: " + contas);
        System.out.println("Menor elemento (first): " + contas.first());
        System.out.println("Maior elemento (last): " + contas.last());
        System.out.println("Logo apos '001 - Conta Corrente' (higher): " + contas.higher("001 - Conta Corrente"));

}
}
