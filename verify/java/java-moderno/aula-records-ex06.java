// verifica: aula records, exemplo 6 do Markdown (05-records.md)
// saida:
// 77.0
// Erro: abaixo do zero absoluto
public class Temperaturas {
    public static void main(String[] args) {
        System.out.println(new Temperatura(25).fahrenheit());
        try {
            new Temperatura(-300);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

record Temperatura(double celsius) {
    Temperatura {
        if (celsius < -273.15) {
            throw new IllegalArgumentException("abaixo do zero absoluto");
        }
    }

    double fahrenheit() {
        return celsius * 9 / 5 + 32;
    }
}
