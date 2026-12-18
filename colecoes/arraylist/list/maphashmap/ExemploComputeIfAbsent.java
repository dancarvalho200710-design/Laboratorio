package arraylist.list.maphashmap;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExemploComputeIfAbsent {
    public static void main(String[] args) {
        Map<String, List<String>> compras = new LinkedHashMap<>();

        compras.computeIfAbsent("Lucas", chave -> new ArrayList<>()).add("Chainsaw Man");

        compras.computeIfAbsent("Lucas", chave -> new ArrayList<>()).add("Dandadan");

        System.out.println(compras);
    }
}
