package aula05;

import java.util.Scanner;

public class CalculoHorasExtras {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o total de horas trabalhadas no mês: ");
        int horasTrabalhadas = leitor.nextInt();
        System.out.print("Digite o valor pago por hora normal: ");
        double valorHoraNormal = leitor.nextDouble();

        if (horasTrabalhadas > 40) {
            int horasExtras = horasTrabalhadas - 40;
            double valorHoraExtra = valorHoraNormal * 1.5;
            double totalExtra = horasExtras * valorHoraExtra;
            System.out.println("Funcionário fez horas extras. Valor a receber pelas extras: R$ " + totalExtra);
        } else {
            System.out.println("Sem horas extras a pagar.");
        }
        leitor.close();
    }
}
