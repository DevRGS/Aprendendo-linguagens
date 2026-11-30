// verifica: aula mapas, exemplo 4 do Markdown (03-mapas.md)
// saida:
// café: R$ 18.9
// leite: R$ 5.5
// pão: R$ 0.75
// [café, leite, pão]
// [18.9, 5.5, 0.75]
import java.util.*;

public class Percorrer {
    public static void main(String[] args) {
        Map<String, Double> precos = new TreeMap<>();
        precos.put("pão", 0.75);
        precos.put("leite", 5.5);
        precos.put("café", 18.9);

        for (Map.Entry<String, Double> par : precos.entrySet()) {
            System.out.println(par.getKey() + ": R$ " + par.getValue());
        }

        System.out.println(precos.keySet());
        System.out.println(precos.values());
    }
}
