// verifica: aula streams, exemplo 4 do Markdown (02-streams.md)
// saida:
// Soma: 25
// Média: 5.0
// Maior: 9
// Letras: 13
import java.util.*;

public class Numeros {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(5, 2, 8, 1, 9);

        int soma = numeros.stream().mapToInt(Integer::intValue).sum();
        double media = numeros.stream().mapToInt(n -> n).average().orElse(0);
        int maior = numeros.stream().mapToInt(n -> n).max().orElse(0);

        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);
        System.out.println("Maior: " + maior);

        List<String> palavras = List.of("sol", "abacaxi", "mar");
        int letras = palavras.stream().mapToInt(String::length).sum();
        System.out.println("Letras: " + letras);
    }
}
