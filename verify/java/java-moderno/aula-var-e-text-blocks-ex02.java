// verifica: aula var-e-text-blocks, exemplo 2 do Markdown (04-var-e-text-blocks.md)
// erro-contem: incompatible types: String cannot be converted to int
// espera: erro-de-compilacao
public class TipoFixo {
    public static void main(String[] args) {
        var idade = 30;
        idade = "trinta";
    }
}
