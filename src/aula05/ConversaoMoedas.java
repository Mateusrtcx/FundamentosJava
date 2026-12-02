package aula05;

import java.util.Scanner;

public class ConversaoMoedas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o valor em Reais (R$): ");
        double valorReais = leitor.nextDouble();

        System.out.print("Escolha a moeda destino (1 - Dólar, 2 - Euro, 3 - Libra): ");
        int codigoMoeda = leitor.nextInt();

        switch (codigoMoeda) {
            case 1:
                System.out.println("Valor em Dólares: $ " + (valorReais / 5.0));
                break;
            case 2:
                System.out.println("Valor em Euros: € " + (valorReais / 5.5));
                break;
            case 3:
                System.out.println("Valor em Libras: £ " + (valorReais / 6.5));
                break;
            default:
                System.out.println("Moeda inválida.");
        }
        leitor.close();
    }
}
