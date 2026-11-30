// verifica: aula classes-e-objetos, exemplo 7 do Markdown (01-classes-e-objetos.md)
// saida:
// true false
public class Teste {
    public static void main(String[] args) {
        Lampada sala = new Lampada();
        Lampada quarto = new Lampada();
        sala.ligar();
        System.out.println(sala.ligada + " " + quarto.ligada);
    }
}

class Lampada {
    boolean ligada;

    void ligar() {
        ligada = true;
    }
}
