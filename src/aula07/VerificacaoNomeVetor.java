package aula07;

import java.util.Scanner;

public class VerificacaoNomeVetor {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String[] nomes = {"Ana", "Bruno", "Carlos"};

        System.out.print("Qual nome deseja verificar? ");
        String nomeDesejado = leitor.nextLine();
        boolean encontrado = false;

        for (String nome : nomes) {
            if (nome.equalsIgnoreCase(nomeDesejado)) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("O nome está presente no vetor.");
        } else {
            System.out.println("O nome não está presente no vetor.");
        }
        leitor.close();
    }
}
