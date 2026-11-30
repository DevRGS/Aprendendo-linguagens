// verifica: aula conjuntos, exemplo 4 do Markdown (02-conjuntos.md)
// saida:
// [Bia, Caio, ana]
// [faca, zebra, ética]
import java.util.*;

public class OrdemNatural {
    public static void main(String[] args) {
        System.out.println(new TreeSet<>(List.of("ana", "Bia", "Caio")));
        System.out.println(new TreeSet<>(List.of("ética", "faca", "zebra")));
    }
}
