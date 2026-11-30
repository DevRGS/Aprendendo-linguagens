// verifica: aula records, exemplo 4 do Markdown (05-records.md)
// espera: excecao IllegalArgumentException
public class Idades {
    public static void main(String[] args) {
        Idade a = new Idade(30);
        System.out.println(a);
        Idade b = new Idade(-1);
        System.out.println(b);
    }
}

record Idade(int valor) {
    Idade {
        if (valor < 0) {
            throw new IllegalArgumentException("idade negativa: " + valor);
        }
    }
}
