// verifica: aula classes-e-objetos, exemplo 5 do Markdown (01-classes-e-objetos.md)
// espera: excecao NullPointerException
public class Nulo {
    public static void main(String[] args) {
        Pessoa p = null;
        p.apresentar();
    }
}

class Pessoa {
    void apresentar() {
        System.out.println("Oi!");
    }
}
