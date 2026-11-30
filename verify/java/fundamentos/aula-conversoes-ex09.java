// verifica: aula conversoes, exemplo 9 do Markdown (02-conversoes.md)
// saida:
// Faltam 1 ano(s) para os 18.
public class Maioridade {
    public static void main(String[] args) {
        String entrada = "17";
        int idade = Integer.parseInt(entrada);
        int faltam = 18 - idade;
        System.out.println("Faltam " + faltam + " ano(s) para os 18.");
    }
}
