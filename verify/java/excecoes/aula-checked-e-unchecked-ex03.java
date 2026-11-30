// verifica: aula checked-e-unchecked, exemplo 3 do Markdown (03-checked-e-unchecked.md)
// erro-contem: unreported exception IOException; must be caught or declared to be thrown
// espera: erro-de-compilacao
import java.nio.file.Files;
import java.nio.file.Path;

public class SemTratar {
    public static void main(String[] args) {
        String conteudo = Files.readString(Path.of("dados.txt"));
        System.out.println(conteudo);
    }
}
