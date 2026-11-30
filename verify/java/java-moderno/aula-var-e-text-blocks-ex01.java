// verifica: aula var-e-text-blocks, exemplo 1 do Markdown (04-var-e-text-blocks.md)
// saida:
// Ana, 30, 1.68
// [8.5]
// {Ana=[7, 9]}
import java.util.*;

public class Var {
    public static void main(String[] args) {
        var nome = "Ana";
        var idade = 30;
        var altura = 1.68;
        var notas = new ArrayList<Double>();
        var notasPorAluno = new HashMap<String, List<Integer>>();

        notas.add(8.5);
        notasPorAluno.put(nome, List.of(7, 9));

        System.out.println(nome + ", " + idade + ", " + altura);
        System.out.println(notas);
        System.out.println(notasPorAluno);
    }
}
