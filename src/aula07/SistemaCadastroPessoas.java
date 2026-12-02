package aula07;

import java.util.Scanner;

public class SistemaCadastroPessoas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Quantas pessoas você deseja cadastrar? ");
        int quantidadePessoas = leitor.nextInt();
        leitor.nextLine();

        String[][] matrizCadastro = new String[quantidadePessoas + 1][4];
        matrizCadastro[0][0] = "ID";
        matrizCadastro[0][1] = "Nome";
        matrizCadastro[0][2] = "E-mail";
        matrizCadastro[0][3] = "Telefone";

        for (int i = 1; i <= quantidadePessoas; i++) {
            System.out.println("Cadastro da pessoa " + i + ":");
            System.out.print("ID: ");
            matrizCadastro[i][0] = leitor.nextLine();
            System.out.print("Nome: ");
            matrizCadastro[i][1] = leitor.nextLine();
            System.out.print("E-mail: ");
            matrizCadastro[i][2] = leitor.nextLine();
            System.out.print("Telefone: ");
            matrizCadastro[i][3] = leitor.nextLine();
        }

        System.out.println("\nTabela de Cadastros:");
        for (int i = 0; i <= quantidadePessoas; i++) {
            System.out.println(matrizCadastro[i][0] + " | " + matrizCadastro[i][1] + " | " + matrizCadastro[i][2] + " | " + matrizCadastro[i][3]);
        }
        leitor.close();
    }
}
