// verifica: aula checked-e-unchecked, exemplo 4 do Markdown (03-checked-e-unchecked.md)
// saida:
// Não consegui ler: dados.txt
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LerArquivo {
    public static void main(String[] args) {
        try {
            System.out.println(ler(Path.of("dados.txt")));
        } catch (IOException e) {
            System.out.println("Não consegui ler: " + e.getMessage());
        }
    }

    static String ler(Path caminho) throws IOException {
        return Files.readString(caminho);
    }
}
