// verifica: aula operadores, exemplo 7 do Markdown (03-operadores.md)
// saida:
// Fim
public class CurtoCircuito {
    public static void main(String[] args) {
        String nome = null;
        if (nome != null && nome.length() > 3) {
            System.out.println("Nome longo");
        }
        System.out.println("Fim");
    }
}
