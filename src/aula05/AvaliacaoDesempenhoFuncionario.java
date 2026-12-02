package aula05;

import java.util.Scanner;

public class AvaliacaoDesempenhoFuncionario {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite a avaliação de desempenho (1 a 5): ");
        int notaDesempenho = leitor.nextInt();

        switch (notaDesempenho) {
            case 1:
                System.out.println("Precisa melhorar");
                break;
            case 2:
                System.out.println("Abaixo da média");
                break;
            case 3:
                System.out.println("Média");
                break;
            case 4:
                System.out.println("Acima da média");
                break;
            case 5:
                System.out.println("Excelente");
                break;
            default:
                System.out.println("Nota inválida.");
        }
        leitor.close();
    }
}
