// verifica: aula checked-e-unchecked, exemplo 5 do Markdown (03-checked-e-unchecked.md)
// saida:
// Média: 7.0
// Erro: Nenhuma nota informada
public class Notas {
    public static void main(String[] args) {
        try {
            System.out.println("Média: " + media(new double[] {8.0, 6.0}));
            System.out.println("Média: " + media(new double[0]));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    static double media(double[] notas) {
        if (notas.length == 0) {
            throw new IllegalArgumentException("Nenhuma nota informada");
        }
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }
}
