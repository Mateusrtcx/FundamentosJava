package aula05;

import java.util.Scanner;

public class NotaEscolar {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite a nota do aluno: ");
        double notaAluno = leitor.nextDouble();

        if (notaAluno >= 7.0) {
            System.out.println("Aluno aprovado.");
        } else if (notaAluno >= 5.0) {
            System.out.println("Aluno em recuperação.");
        } else {
            System.out.println("Aluno reprovado.");
        }
        leitor.close();
    }
}
