// verifica: aula listas, exemplo 8 do Markdown (01-listas.md)
// saida:
// [macarrão, café]
// Itens: 2
import java.util.*;

public class ListaDeCompras {
    public static void main(String[] args) {
        List<String> compras = new ArrayList<>();
        compras.add("arroz");
        compras.add("feijão");
        compras.add("café");
        compras.set(compras.indexOf("feijão"), "macarrão");
        compras.remove("arroz");
        System.out.println(compras);
        System.out.println("Itens: " + compras.size());
    }
}
