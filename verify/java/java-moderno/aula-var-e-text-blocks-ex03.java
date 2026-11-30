// verifica: aula var-e-text-blocks, exemplo 3 do Markdown (04-var-e-text-blocks.md)
// saida:
// {
//   "nome": "Ana",
//   "idade": 30
// }
public class TextBlock {
    public static void main(String[] args) {
        String json = """
            {
              "nome": "Ana",
              "idade": 30
            }
            """;
        System.out.print(json);
    }
}
