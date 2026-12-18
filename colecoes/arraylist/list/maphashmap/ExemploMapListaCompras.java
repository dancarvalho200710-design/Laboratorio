package arraylist.list.maphashmap;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExemploMapListaCompras {
    public static void main(String[] args) {
        Map<String, List<String>> compras = new LinkedHashMap<>();

        List<String> mangasDaniel = new ArrayList<>();
        mangasDaniel.add("Vagabond");
        mangasDaniel.add("Berserk");
        compras.put("Daniel", mangasDaniel);

        List<String> mangasAna = new ArrayList<>();
        mangasAna.add("Vinland Saga");
        mangasAna.add("Boruto");
        mangasAna.add("One Piece");
        compras.put("Ana", mangasAna);

        compras.get("Daniel").add("Monster");
        compras.get("Daniel").add("Naruto");

        System.out.println("--- keySet (pessoas) ---");
        for (String pessoa : compras.keySet()) {
            System.out.println(pessoa);
        }

        System.out.println("--- values (listas de mangas) ---");
        for (List<String> lista : compras.values()) {
            System.out.println(lista);
        }

        System.out.println("--- entrySet (pessoa -> mangas) ---");
        for (Map.Entry<String, List<String>> entrada : compras.entrySet()) {
            System.out.println(entrada.getKey() + " -> " + entrada.getValue());
        }

        System.out.println("--- consultas ---");
        System.out.println("Daniel: " + compras.get("Daniel"));
        System.out.println("Lucas (nao existe, get normal): " + compras.get("Lucas"));
        System.out.println("Lucas (getOrDefault): " + compras.getOrDefault("Lucas", List.of()));
    }
}
