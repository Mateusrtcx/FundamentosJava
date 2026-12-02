package aula05;

import java.util.Scanner;

public class VerificacaoAcessoSistema {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite a sua idade: ");
        int idadeUsuario = leitor.nextInt();

        if (idadeUsuario >= 18) {
            System.out.println("Acesso permitido.");
        } else {
            System.out.println("Acesso negado.");
        }
        leitor.close();
    }
}
