package arraylist.list.maphashmap;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExemploComputeIfAbsent {
    public static void main(String[] args) {
        Map<String, List<String>> compras = new LinkedHashMap<>();

        // Lucas nao existe ainda: cria o ArrayList, guarda no Map e retorna ele para o .add(...)
        compras.computeIfAbsent("Lucas", chave -> new ArrayList<>()).add("Chainsaw Man");

        // Lucas ja existe: NAO cria lista nova, pega a mesma e adiciona outro manga
        compras.computeIfAbsent("Lucas", chave -> new ArrayList<>()).add("Dandadan");

        System.out.println(compras);
    }
}
