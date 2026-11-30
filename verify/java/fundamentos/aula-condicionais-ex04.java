// verifica: aula condicionais, exemplo 4 do Markdown (04-condicionais.md)
// saida:
// Entrada liberada
public class Entrada {
    public static void main(String[] args) {
        int idade = 16;
        boolean acompanhado = true;
        if (idade >= 18 || acompanhado) {
            System.out.println("Entrada liberada");
        } else {
            System.out.println("Entrada negada");
        }
    }
}
