// verifica: aula arrays, exemplo 5 do Markdown (06-arrays.md)
// saida:
// Média: 7.75
// Maior nota: 9.0
public class MediaDaTurma {
    public static void main(String[] args) {
        double[] notas = {7.5, 9.0, 6.0, 8.5};
        double soma = 0;
        double maior = notas[0];
        for (double nota : notas) {
            soma += nota;
            if (nota > maior) {
                maior = nota;
            }
        }
        System.out.println("Média: " + soma / notas.length);
        System.out.println("Maior nota: " + maior);
    }
}
