package aula04;

public class ComparacaoNumeros {
    public static void main(String[] args) {
        int primeiroNumero = 10;
        int segundoNumero = 20;

        System.out.println("Igual: " + (primeiroNumero == segundoNumero));
        System.out.println("Diferente: " + (primeiroNumero != segundoNumero));
        System.out.println("Menor que: " + (primeiroNumero < segundoNumero));
        System.out.println("Maior que: " + (primeiroNumero > segundoNumero));
        System.out.println("Menor ou igual: " + (primeiroNumero <= segundoNumero));
        System.out.println("Maior ou igual: " + (primeiroNumero >= segundoNumero));
    }
}
