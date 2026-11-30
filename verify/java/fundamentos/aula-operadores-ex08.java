// verifica: aula operadores, exemplo 8 do Markdown (03-operadores.md)
// saida:
// Aprovado
public class Ternario {
    public static void main(String[] args) {
        int nota = 75;
        String situacao = (nota >= 60) ? "Aprovado" : "Reprovado";
        System.out.println(situacao);
    }
}
