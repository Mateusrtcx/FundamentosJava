package aula06;

import java.util.Scanner;

public class CalculoFatorial {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número inteiro positivo: ");
        int numero = leitor.nextInt();
        long fatorial = 1;
        int contador = 1;

        if (numero > 0) {
            do {
                fatorial *= contador;
                contador++;
            } while (contador <= numero);
        }

        System.out.println("Fatorial de " + numero + " é " + fatorial);
        leitor.close();
    }
}
