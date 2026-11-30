// verifica: aula try-with-resources, exemplo 1 do Markdown (05-try-with-resources.md)
// saida:
// Erro ao ler: dados.txt
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;

public class PrimeiraLinha {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(Path.of("dados.txt"))) {
            System.out.println(sc.nextLine());
        } catch (IOException e) {
            System.out.println("Erro ao ler: " + e.getMessage());
        }
    }
}
