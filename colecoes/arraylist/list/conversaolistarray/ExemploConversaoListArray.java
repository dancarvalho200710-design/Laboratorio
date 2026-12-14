package arraylist.list.conversaolistarray;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ExemploConversaoListArray {
    public static void main(String[] args) {
       
        List<String> contas = new ArrayList<>();
        contas.add("001 - Conta Corrente");
        contas.add("002 - Conta Poupanca");

        String[] arrayContas = contas.toArray(new String[0]);
        System.out.println("Array convertido: " + Arrays.toString(arrayContas));

        
        String[] originais = {"A", "B", "C"};
        List<String> listaComLink = Arrays.asList(originais);

        listaComLink.set(0, "X"); 
        System.out.println("Array apos alterar listaComLink: " + Arrays.toString(originais)); 

        originais[1] = "Y"; 
        System.out.println("listaComLink apos alterar array: " + listaComLink);

        
        List<String> listaIndependente = new ArrayList<>(Arrays.asList(originais));
        listaIndependente.add("D");
        listaIndependente.add("T");
        System.out.println("Lista independente: " + listaIndependente);
        System.out.println("Array original continua intacto: " + Arrays.toString(originais));
    }
}
