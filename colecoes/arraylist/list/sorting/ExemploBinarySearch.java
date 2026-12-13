package arraylist.list.sorting;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class ExemploBinarySearch {
    public static void main(String[] args) {
        List<String> contas = new ArrayList<>();
        contas.add("003 - Conta Salario");
        contas.add("001 - Conta Corrente");
        contas.add("002 - Conta Poupanca");
        contas.add("0011- Conta Teste");

        // 1. Primeiro ordena (essencial para binarySearch funcionar bem)
        Collections.sort(contas);
        System.out.println("Lista ordenada: " + contas);

        // 2. Procura o item e recebe o INDICE (posicao comecando do 0)
        int indiceEncontrado = Collections.binarySearch(contas, "002 - Conta Poupanca");
        System.out.println("Indice da Conta Poupanca: " + indiceEncontrado);

        // 3. Procura algo que NAO existe na lista
        int indiceNaoExiste = Collections.binarySearch(contas, "999 - Conta Inexistente");
        System.out.println("Indice quando nao existe: " + indiceNaoExiste);
    }
}

