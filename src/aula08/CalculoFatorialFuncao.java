package aula08;

public class CalculoFatorialFuncao {
    public static long calcularFatorial(int numero) {
        long fatorial = 1;
        for (int i = 1; i <= numero; i++) {
            fatorial *= i;
        }
        return fatorial;
    }

    public static void main(String[] args) {
        long resultadoFatorial = calcularFatorial(5);
        System.out.println("Fatorial: " + resultadoFatorial);
    }
}
