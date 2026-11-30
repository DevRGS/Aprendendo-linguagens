// verifica: aula var-e-text-blocks, exemplo 5 do Markdown (04-var-e-text-blocks.md)
// saida:
// === RECIBO ===
// Cliente: Caio
// Produto: Mochila
// Quantidade: 2
public class Recibo {
    public static void main(String[] args) {
        var cliente = "Caio";
        var produto = "Mochila";
        var quantidade = 2;
        var recibo = """
            === RECIBO ===
            Cliente: %s
            Produto: %s
            Quantidade: %d
            """.formatted(cliente, produto, quantidade);
        System.out.print(recibo);
    }
}
