package aula08;

public class SomaDoisNumerosFuncao {
    public static int somar(int primeiroNumero, int segundoNumero) {
        return primeiroNumero + segundoNumero;
    }

    public static void main(String[] args) {
        int resultadoSoma = somar(10, 20);
        System.out.println("Soma: " + resultadoSoma);
    }
}
