// verifica: aula ordenacao, exemplo 5 do Markdown (05-ordenacao.md)
// saida:
// [Ana: 95, Bia: 80, Caio: 80]
import java.util.*;

public class Ranking {
    public static void main(String[] args) {
        List<Jogador> jogadores = new ArrayList<>(List.of(
            new Jogador("Caio", 80),
            new Jogador("Ana", 95),
            new Jogador("Bia", 80)
        ));
        jogadores.sort(Comparator.comparingInt(Jogador::getPontos).reversed()
            .thenComparing(Jogador::getNome));
        System.out.println(jogadores);
    }
}

class Jogador {
    private String nome;
    private int pontos;

    Jogador(String nome, int pontos) {
        this.nome = nome;
        this.pontos = pontos;
    }

    String getNome() {
        return nome;
    }

    int getPontos() {
        return pontos;
    }

    @Override
    public String toString() {
        return nome + ": " + pontos;
    }
}
