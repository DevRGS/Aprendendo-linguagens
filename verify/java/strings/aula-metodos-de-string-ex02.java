// verifica: aula metodos-de-string, exemplo 2 do Markdown (02-metodos-de-string.md)
// saida:
// [ANA SOUZA]
// ana.souza
public class Encadeamento {
    public static void main(String[] args) {
        String entrada = "   ana souza   ";
        String nome = entrada.strip().toUpperCase();
        System.out.println("[" + nome + "]");

        String email = "Ana.Souza@Exemplo.com";
        String usuario = email.substring(0, email.indexOf("@")).toLowerCase();
        System.out.println(usuario);
    }
}
