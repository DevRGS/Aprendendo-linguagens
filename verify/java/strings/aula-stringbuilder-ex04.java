// verifica: aula stringbuilder, exemplo 4 do Markdown (03-stringbuilder.md)
// saida:
// arroz, feijão, café
import java.util.*;

public class ListaComVirgulas {
    public static void main(String[] args) {
        List<String> itens = List.of("arroz", "feijão", "café");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < itens.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(itens.get(i));
        }
        System.out.println(sb);
    }
}
