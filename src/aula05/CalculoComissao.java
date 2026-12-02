package aula05;

import java.util.Scanner;

public class CalculoComissao {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o valor total das vendas: ");
        double totalVendas = leitor.nextDouble();
        double comissao = 0.0;

        if (totalVendas < 1000.0) {
            comissao = totalVendas * 0.05;
        } else if (totalVendas <= 5000.0) {
            comissao = totalVendas * 0.10;
        } else {
            comissao = totalVendas * 0.15;
        }

        System.out.println("Valor da comissão: R$ " + comissao);
        leitor.close();
    }
}
