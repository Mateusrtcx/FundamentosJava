package aula07;

import java.util.Scanner;

public class BuscaCaracterVetor {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String[] vetorLetras = {"A", "B", "C", "D", "E", "F"};

        System.out.print("Digite uma letra para buscar: ");
        String letraBuscada = leitor.next();
        boolean encontrada = false;

        for (int i = 0; i < vetorLetras.length; i++) {
            if (vetorLetras[i].equalsIgnoreCase(letraBuscada)) {
                System.out.println("Letra encontrada na posição: " + i);
                encontrada = true;
                break;
            }
        }

        if (!encontrada) {
            System.out.println("Letra não está presente no vetor.");
        }
        leitor.close();
    }
}
