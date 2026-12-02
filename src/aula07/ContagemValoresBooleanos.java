package aula07;

import java.util.Scanner;

public class ContagemValoresBooleanos {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        boolean[] vetorBooleanos = new boolean[8];
        int contadorTrue = 0;

        for (int i = 0; i < vetorBooleanos.length; i++) {
            System.out.print("Digite true ou false para a posição " + i + ": ");
            vetorBooleanos[i] = leitor.nextBoolean();
            if (vetorBooleanos[i]) {
                contadorTrue++;
            }
        }

        System.out.println("Quantidade de valores true inseridos: " + contadorTrue);
        leitor.close();
    }
}
