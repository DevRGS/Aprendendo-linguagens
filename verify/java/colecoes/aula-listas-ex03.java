// verifica: aula listas, exemplo 3 do Markdown (01-listas.md)
// saida:
// [maçã, uva]
// [pera, maçã, uva]
// [pera, maçã, kiwi]
// [pera, kiwi]
// true
// -1
// false
import java.util.*;

public class Frutas {
    public static void main(String[] args) {
        List<String> frutas = new ArrayList<>();
        frutas.add("maçã");
        frutas.add("uva");
        System.out.println(frutas);

        frutas.add(0, "pera");
        System.out.println(frutas);

        frutas.set(2, "kiwi");
        System.out.println(frutas);

        frutas.remove("maçã");
        System.out.println(frutas);

        System.out.println(frutas.contains("kiwi"));
        System.out.println(frutas.indexOf("uva"));
        System.out.println(frutas.isEmpty());
    }
}
