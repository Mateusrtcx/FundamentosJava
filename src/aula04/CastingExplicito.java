package aula04;

public class CastingExplicito {
    public static void main(String[] args) {
        double valorDouble = 99.99;
        int valorInteiro = (int) valorDouble;

        System.out.println("Valor double original: " + valorDouble);
        System.out.println("Valor inteiro convertido: " + valorInteiro);
    }
}
