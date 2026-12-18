package arraylist.list.maphashmap;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExemploMapListaCompras {
    public static void main(String[] args) {
        Map<String, List<String>> compras = new LinkedHashMap<>();

        // Associando manualmente (jeito explicito, sem atalho de Java 8)
        List<String> mangasDaniel = new ArrayList<>();
        mangasDaniel.add("Vagabond");
        mangasDaniel.add("Berserk");
        compras.put("Daniel", mangasDaniel);

        List<String> mangasAna = new ArrayList<>();
        mangasAna.add("Vinland Saga");
        mangasAna.add("Boruto");
        mangasAna.add("One Piece");
        compras.put("Ana", mangasAna);

        // Daniel comprou outro manga: pega a lista existente e adiciona nela
        compras.get("Daniel").add("Monster");
        compras.get("Daniel").add("Naruto");

        // 1) keySet(): so as chaves (quem comprou)
        System.out.println("--- keySet (pessoas) ---");
        for (String pessoa : compras.keySet()) {
            System.out.println(pessoa);
        }

        // 2) values(): so os valores (as listas de mangas)
        System.out.println("--- values (listas de mangas) ---");
        for (List<String> lista : compras.values()) {
            System.out.println(lista);
        }

        // 3) entrySet(): o par chave + valor junto (o mais completo)
        System.out.println("--- entrySet (pessoa -> mangas) ---");
        for (Map.Entry<String, List<String>> entrada : compras.entrySet()) {
            System.out.println(entrada.getKey() + " -> " + entrada.getValue());
        }

        // 4) get() e getOrDefault(): buscando uma pessoa especifica
        System.out.println("--- consultas ---");
        System.out.println("Daniel: " + compras.get("Daniel"));
        System.out.println("Lucas (nao existe, get normal): " + compras.get("Lucas")); // null
        System.out.println("Lucas (getOrDefault): " + compras.getOrDefault("Lucas", List.of()));
    }
}
