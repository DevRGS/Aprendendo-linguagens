// verifica: aula static-e-final, exemplo 3 do Markdown (06-static-e-final.md)
// erro-contem: non-static variable id cannot be referenced from a static context
// espera: erro-de-compilacao
public class Contexto {
    int id = 5;

    public static void main(String[] args) {
        System.out.println(id);
    }
}
