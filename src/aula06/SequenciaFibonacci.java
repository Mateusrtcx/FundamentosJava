package aula06;

public class SequenciaFibonacci {
    public static void main(String[] args) {
        int primeiroTermo = 0;
        int segundoTermo = 1;
        int contador = 1;

        System.out.println("Primeiros 10 números de Fibonacci:");
        while (contador <= 10) {
            System.out.println(primeiroTermo);
            int proximoTermo = primeiroTermo + segundoTermo;
            primeiroTermo = segundoTermo;
            segundoTermo = proximoTermo;
            contador++;
        }
    }
}
