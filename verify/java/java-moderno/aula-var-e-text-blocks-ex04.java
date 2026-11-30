// verifica: aula var-e-text-blocks, exemplo 4 do Markdown (04-var-e-text-blocks.md)
// saida:
// Olá, Ana!
// Seu pedido nº 1234 foi enviado.
public class Modelo {
    public static void main(String[] args) {
        String modelo = """
            Olá, %s!
            Seu pedido nº %d foi enviado.
            """;
        System.out.print(modelo.formatted("Ana", 1234));
    }
}
