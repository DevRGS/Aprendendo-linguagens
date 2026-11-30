// verifica: aula string-imutavel, exemplo 6 do Markdown (01-string-imutavel.md)
// saida:
// Acesso liberado
// false
public class Senha {
    public static void main(String[] args) {
        final String SENHA = "Java2024";
        String parte = "Java";
        String digitada = parte + 2024;
        if (digitada.equals(SENHA)) {
            System.out.println("Acesso liberado");
        } else {
            System.out.println("Senha incorreta");
        }
        System.out.println(digitada == SENHA);
    }
}
