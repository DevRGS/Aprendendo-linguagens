// verifica: aula conjuntos, exemplo 2 do Markdown (02-conjuntos.md)
// saida:
// Cadastrado: ana@ex.com
// Cadastrado: bia@ex.com
// Já existe: ana@ex.com
import java.util.*;

public class Cadastro {
    public static void main(String[] args) {
        String[] emails = {"ana@ex.com", "bia@ex.com", "ana@ex.com"};
        Set<String> cadastrados = new HashSet<>();
        for (String email : emails) {
            if (cadastrados.add(email)) {
                System.out.println("Cadastrado: " + email);
            } else {
                System.out.println("Já existe: " + email);
            }
        }
    }
}
