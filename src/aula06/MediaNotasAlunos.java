package aula06;

import java.util.Scanner;

public class MediaNotasAlunos {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double somaNotas = 0.0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite a nota " + i + ": ");
            somaNotas += leitor.nextDouble();
        }

        double media = somaNotas / 5.0;
        System.out.println("A média das notas é: " + media);
        leitor.close();
    }
}
