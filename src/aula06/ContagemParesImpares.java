package aula06;

import java.util.Scanner;

public class ContagemParesImpares {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int quantidadePares = 0;
        int quantidadeImpares = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o número " + i + ": ");
            int numero = leitor.nextInt();
            if (numero % 2 == 0) {
                quantidadePares++;
            } else {
                quantidadeImpares++;
            }
        }

        System.out.println("Quantidade de pares: " + quantidadePares);
        System.out.println("Quantidade de ímpares: " + quantidadeImpares);
        leitor.close();
    }
}
