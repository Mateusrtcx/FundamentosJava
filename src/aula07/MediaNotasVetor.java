package aula07;

import java.util.Scanner;

public class MediaNotasVetor {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double[] notas = new double[4];
        double soma = 0.0;

        for (int i = 0; i < 4; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = leitor.nextDouble();
            soma += notas[i];
        }

        double media = soma / 4.0;
        System.out.println("Média das notas: " + media);
        leitor.close();
    }
}
