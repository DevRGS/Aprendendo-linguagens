// verifica: aula abstratas-e-interfaces, exemplo 5 do Markdown (05-abstratas-e-interfaces.md)
// saida:
// Olá, ANA
// Olá, mundo
// Olá, Caio
public class Recepcao {
    public static void main(String[] args) {
        System.out.println(new Visitante().saudar());
        System.out.println(Saudacao.saudacaoPadrao());
        System.out.println(Saudacao.PREFIXO + "Caio");
    }
}

interface Saudacao {
    String PREFIXO = "Olá, ";

    String nome();

    default String saudar() {
        return PREFIXO + formatar(nome());
    }

    static String saudacaoPadrao() {
        return PREFIXO + "mundo";
    }

    private String formatar(String s) {
        return s.toUpperCase();
    }
}

class Visitante implements Saudacao {
    @Override
    public String nome() {
        return "Ana";
    }
}
