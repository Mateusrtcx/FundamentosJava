package aula05;

import java.util.Scanner;

public class DescontoCompra {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o valor da compra: ");
        double valorCompra = leitor.nextDouble();

        if (valorCompra > 100.0) {
            valorCompra = valorCompra * 0.9;
            System.out.println("Desconto aplicado! Valor final: R$ " + valorCompra);
        } else {
            System.out.println("Sem desconto. Valor final: R$ " + valorCompra);
        }
        leitor.close();
    }
}
