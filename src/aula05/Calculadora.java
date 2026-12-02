package aula05;

import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        double primeiroNumero = leitor.nextDouble();
        System.out.print("Digite o segundo número: ");
        double segundoNumero = leitor.nextDouble();

        System.out.println("Escolha a operação (1 - Soma, 2 - Subtração, 3 - Multiplicação, 4 - Divisão): ");
        int escolhaOperacao = leitor.nextInt();

        switch (escolhaOperacao) {
            case 1:
                System.out.println("Resultado: " + (primeiroNumero + segundoNumero));
                break;
            case 2:
                System.out.println("Resultado: " + (primeiroNumero - segundoNumero));
                break;
            case 3:
                System.out.println("Resultado: " + (primeiroNumero * segundoNumero));
                break;
            case 4:
                if (segundoNumero != 0) {
                    System.out.println("Resultado: " + (primeiroNumero / segundoNumero));
                } else {
                    System.out.println("Erro: Divisão por zero.");
                }
                break;
            default:
                System.out.println("Operação inválida.");
        }
        leitor.close();
    }
}
