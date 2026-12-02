package aula07;

import java.util.Scanner;

public class SomaMatrizDoisPorTres {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[][] matriz = new int[2][3];
        int somaTotal = 0;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite o valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = leitor.nextInt();
                somaTotal += matriz[i][j];
            }
        }

        System.out.println("Soma total dos valores da matriz: " + somaTotal);
        leitor.close();
    }
}
