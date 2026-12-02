package aula05;

import java.util.Scanner;

public class DeterminacaoTurnoDia {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite a hora atual (0 a 23): ");
        int horaAtual = leitor.nextInt();

        if (horaAtual >= 5 && horaAtual < 12) {
            System.out.println("Turno: Manhã");
        } else if (horaAtual >= 12 && horaAtual < 18) {
            System.out.println("Turno: Tarde");
        } else if (horaAtual >= 18 && horaAtual < 22) {
            System.out.println("Turno: Noite");
        } else {
            System.out.println("Turno: Madrugada");
        }
        leitor.close();
    }
}
