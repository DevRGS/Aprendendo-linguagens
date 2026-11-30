// verifica: aula conjuntos, exemplo 1 do Markdown (02-conjuntos.md)
// saida:
// true
// true
// false
// 2
// true
// false
// [java]
import java.util.*;

public class Tags {
    public static void main(String[] args) {
        Set<String> tags = new HashSet<>();
        System.out.println(tags.add("java"));
        System.out.println(tags.add("sql"));
        System.out.println(tags.add("java"));

        System.out.println(tags.size());
        System.out.println(tags.contains("sql"));
        System.out.println(tags.contains("python"));

        tags.remove("sql");
        System.out.println(tags);
    }
}
