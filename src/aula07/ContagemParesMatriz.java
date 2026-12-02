package aula07;

import java.util.Scanner;

public class ContagemParesMatriz {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        int contadorPares = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite o número para [" + i + "][" + j + "]: ");
                matriz[i][j] = leitor.nextInt();
                if (matriz[i][j] % 2 == 0) {
                    contadorPares++;
                }
            }
        }

        System.out.println("Quantidade de números pares na matriz: " + contadorPares);
        leitor.close();
    }
}
