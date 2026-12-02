package aula06;

import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacaoNumero {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Random gerador = new Random();
        int numeroSecreto = gerador.nextInt(100) + 1;
        int palpite;
        int tentativas = 0;

        do {
            System.out.print("Adivinhe o número (entre 1 e 100): ");
            palpite = leitor.nextInt();
            tentativas++;

            if (palpite < numeroSecreto) {
                System.out.println("Muito baixo! Tente novamente.");
            } else if (palpite > numeroSecreto) {
                System.out.println("Muito alto! Tente novamente.");
            } else {
                System.out.println("Parabéns! Você acertou em " + tentativas + " tentativas.");
            }
        } while (palpite != numeroSecreto);

        leitor.close();
    }
}
