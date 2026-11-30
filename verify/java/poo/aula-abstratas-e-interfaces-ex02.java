// verifica: aula abstratas-e-interfaces, exemplo 2 do Markdown (05-abstratas-e-interfaces.md)
// erro-contem: Forma is abstract; cannot be instantiated
// espera: erro-de-compilacao
public class Instanciar {
    public static void main(String[] args) {
        Forma f = new Forma();
    }
}

abstract class Forma {
    abstract double area();
}
