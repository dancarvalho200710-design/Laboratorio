package arraylist.list.navigablemap.priority.queue.treemap;

import java.util.NavigableMap;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TreeMap;

public class ExemploFechamentoColecoes {
    public static void main(String[] args) {
        NavigableMap<String, String> contasPorCodigo = new TreeMap<>();
        contasPorCodigo.put("003", "Conta Salario");
        contasPorCodigo.put("001", "Conta Corrente");
        contasPorCodigo.put("002", "Conta Poupanca");

        System.out.println("TreeMap ordenado pelas chaves: " + contasPorCodigo);
        System.out.println("Chave logo apos 001: " + contasPorCodigo.higherKey("001"));
        System.out.println("Chave logo antes de 003: " + contasPorCodigo.lowerKey("003"));

        Queue<Integer> filaSenhas = new PriorityQueue<>();
        filaSenhas.offer(30);
        filaSenhas.offer(10);
        filaSenhas.offer(20);

        System.out.println("Print direto (nao e garantia de ordem total): " + filaSenhas);
        while (!filaSenhas.isEmpty()) {
            System.out.println("Chamando senha (poll): " + filaSenhas.poll());
    }
}
}
