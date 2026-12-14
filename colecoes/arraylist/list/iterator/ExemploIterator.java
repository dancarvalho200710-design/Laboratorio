package arraylist.list.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExemploIterator {
    public static void main(String[] args) {
        List<String> contas = new ArrayList<>();
        contas.add("001 - Conta Corrente");
        contas.add("002 - Conta Poupanca");
        contas.add("003 - Conta Salario");

        Iterator<String> iterator = contas.iterator();

        while (iterator.hasNext()) {
            String conta = iterator.next();
            if (conta.contains("Poupanca")) {
                iterator.remove();
            }
        }

        System.out.println("Lista apos remocao: " + contas);
    }
}
