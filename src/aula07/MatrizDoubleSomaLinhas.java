package aula07;

import java.util.Scanner;

public class MatrizDoubleSomaLinhas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double[][] matriz = new double[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Digite o valor real para [" + i + "][" + j + "]: ");
                matriz[i][j] = leitor.nextDouble();
            }
        }

        for (int i = 0; i < 2; i++) {
            double somaLinha = 0.0;
            for (int j = 0; j < 2; j++) {
                somaLinha += matriz[i][j];
            }
            System.out.println("Soma dos valores da linha " + i + ": " + somaLinha);
        }
        leitor.close();
    }
}
