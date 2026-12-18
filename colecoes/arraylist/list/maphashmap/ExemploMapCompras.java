package arraylist.list.maphashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class ExemploMapCompras {
    public static void main(String[] args) {
        Map<String, String> comprasHash = new HashMap<>();
        comprasHash.put("Daniel", "Vagabond");
        comprasHash.put("Daniel", "Monster");
        comprasHash.put("Ana", "Berserk");
        comprasHash.put("Iago", "One piece");

        Map<String, String> comprasOrdenadas = new LinkedHashMap<>();
        comprasOrdenadas.put("Daniel", "Vagabond");
        comprasOrdenadas.put("Ana", "Berserk");
        comprasOrdenadas.put("Lucas", "Vinland Saga");
        comprasOrdenadas.put("Bocais", "Naruto");

        System.out.println("HashMap (sem ordem garantida): " + comprasHash);
        System.out.println("LinkedHashMap (ordem de insercao): " + comprasOrdenadas);
        System.out.println("Manga do Daniel no HashMap: " + comprasHash.get("Daniel"));
    }
}
