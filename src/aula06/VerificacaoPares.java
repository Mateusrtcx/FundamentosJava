package aula06;

import java.util.Scanner;
import java.util.ArrayList;

public class VerificacaoPares {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ArrayList<Integer> numerosPares = new ArrayList<>();
        ArrayList<Integer> numerosImpares = new ArrayList<>();

        while (true) {
            System.out.print("Digite um número inteiro (negativo para parar): ");
            int numero = leitor.nextInt();

            if (numero < 0) {
                break;
            }

            if (numero > 100) {
                System.out.println("Número muito grande, interrupção realizada");
                break;
            }

            if (numero % 2 == 0) {
                numerosPares.add(numero);
            } else {
                numerosImpares.add(numero);
            }
        }

        System.out.println("Números pares digitados: " + numerosPares);
        System.out.println("Números ímpares digitados: " + numerosImpares);
        leitor.close();
    }
}
