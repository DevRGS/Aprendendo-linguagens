// verifica: aula iteracao, exemplo 1 do Markdown (04-iteracao.md)
// saida:
// Olá, Ana
// Olá, Bia
// Olá, Caio
// Soma: 60
import java.util.*;

public class ForEach {
    public static void main(String[] args) {
        List<String> nomes = List.of("Ana", "Bia", "Caio");
        for (String nome : nomes) {
            System.out.println("Olá, " + nome);
        }

        Set<Integer> numeros = new TreeSet<>(List.of(30, 10, 20));
        int soma = 0;
        for (int n : numeros) {
            soma += n;
        }
        System.out.println("Soma: " + soma);
    }
}
