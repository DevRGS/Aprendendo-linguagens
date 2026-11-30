// verifica: aula lacos, exemplo 1 do Markdown (05-lacos.md)
// saida:
// Volta 1
// Volta 2
// Volta 3
// Fim
public class Contagem {
    public static void main(String[] args) {
        int contador = 1;
        while (contador <= 3) {
            System.out.println("Volta " + contador);
            contador++;
        }
        System.out.println("Fim");
    }
}
