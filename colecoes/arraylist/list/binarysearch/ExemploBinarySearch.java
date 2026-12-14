package arraylist.list.binarysearch;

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
        
        Collections.sort(contas);
        System.out.println("Lista ordenada: " + contas);
        
        int indiceEncontrado = Collections.binarySearch(contas, "002 - Conta Poupanca");
        System.out.println("Indice da Conta Poupanca: " + indiceEncontrado);

        int indiceNaoExiste = Collections.binarySearch(contas, "999 - Conta Inexistente");
        System.out.println("Indice quando nao existe: " + indiceNaoExiste);
    }
}

