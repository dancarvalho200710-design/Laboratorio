package arraylist.list;

import java.util.ArrayList;
import java.util.List;

public class ColecaoList {
    public static void main(String[] args) {
        List<String> contas = new ArrayList<>();
        // 1. Adicionar elementos
        contas.add("001 - Conta Corrente");
        contas.add("002 - Conta Poupanca");
        contas.add("003 - Conta Salario");

        // 2. Acessar pelo índice (Começa com 0, igual array e vetor em C)
        System.out.println("Primeira:"+ contas.get(0));
        System.out.println("Quantidade:"+ contas.size());

        // 3. Remover item
        boolean removeu = contas.remove("002 - Conta Poupanca"); 
        System.out.println("Removeu:" + removeu);
        System.out.println("Após remover:" + contas);
        
        // 4. Buscar se existe
        System.out.println("Contem 003? " + contas.contains("003 - Conta Salario"));

    }
}

