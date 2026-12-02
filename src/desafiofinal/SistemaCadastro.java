package desafiofinal;

import java.util.Scanner;

public class SistemaCadastro {

    public static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE CADASTRO ===");
        System.out.println("1. Cadastrar pessoa");
        System.out.println("2. Ver pessoas cadastradas");
        System.out.println("3. Atualizar dados");
        System.out.println("4. Excluir cadastro");
        System.out.println("5. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Quantas pessoas você quer cadastrar no total? ");
        int totalPessoas = scanner.nextInt();
        scanner.nextLine();

        String[][] tabelaCadastro = new String[totalPessoas + 1][4];
        tabelaCadastro[0][0] = "ID";
        tabelaCadastro[0][1] = "Nome";
        tabelaCadastro[0][2] = "E-mail";
        tabelaCadastro[0][3] = "Telefone";

        for (int i = 1; i <= totalPessoas; i++) {
            tabelaCadastro[i][0] = "";
            tabelaCadastro[i][1] = "";
            tabelaCadastro[i][2] = "";
            tabelaCadastro[i][3] = "";
        }

        int opcao = 0;

        do {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    boolean cadastrou = false;
                    for (int i = 1; i <= totalPessoas; i++) {
                        if (tabelaCadastro[i][0].equals("")) {
                            System.out.print("Digite o ID: ");
                            tabelaCadastro[i][0] = scanner.nextLine();
                            System.out.print("Digite o Nome: ");
                            tabelaCadastro[i][1] = scanner.nextLine();
                            System.out.print("Digite o E-mail: ");
                            tabelaCadastro[i][2] = scanner.nextLine();
                            System.out.print("Digite o Telefone: ");
                            tabelaCadastro[i][3] = scanner.nextLine();
                            System.out.println("Cadastro realizado com sucesso!");
                            cadastrou = true;
                            break;
                        }
                    }
                    if (!cadastrou) {
                        System.out.println("Limite máximo de cadastros atingido!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- LISTA DE PESSOAS CADASTRADAS ---");
                    for (int i = 0; i <= totalPessoas; i++) {
                        if (i == 0 || !tabelaCadastro[i][0].equals("")) {
                            System.out.println(tabelaCadastro[i][0] + " | " + 
                                             tabelaCadastro[i][1] + " | " + 
                                             tabelaCadastro[i][2] + " | " + 
                                             tabelaCadastro[i][3]);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o ID da pessoa que deseja atualizar: ");
                    String idBusca = scanner.nextLine();
                    boolean achouAtualizar = false;

                    for (int i = 1; i <= totalPessoas; i++) {
                        if (tabelaCadastro[i][0].equals(idBusca)) {
                            System.out.print("Novo Nome: ");
                            tabelaCadastro[i][1] = scanner.nextLine();
                            System.out.print("Novo E-mail: ");
                            tabelaCadastro[i][2] = scanner.nextLine();
                            System.out.print("Novo Telefone: ");
                            tabelaCadastro[i][3] = scanner.nextLine();
                            System.out.println("Dados atualizados com sucesso!");
                            achouAtualizar = true;
                            break;
                        }
                    }
                    if (!achouAtualizar) {
                        System.out.println("Pessoa com esse ID não foi encontrada.");
                    }
                    break;

                case 4:
                    System.out.print("Digite o ID da pessoa que deseja excluir: ");
                    String idExcluir = scanner.nextLine();
                    boolean achouExcluir = false;

                    for (int i = 1; i <= totalPessoas; i++) {
                        if (tabelaCadastro[i][0].equals(idExcluir)) {
                            tabelaCadastro[i][0] = "";
                            tabelaCadastro[i][1] = "";
                            tabelaCadastro[i][2] = "";
                            tabelaCadastro[i][3] = "";
                            System.out.println("Cadastro excluído com sucesso!");
                            achouExcluir = true;
                            break;
                        }
                    }
                    if (!achouExcluir) {
                        System.out.println("Pessoa não encontrada.");
                    }
                    break;

                case 5:
                    System.out.println("Encerrando o programa. Até mais!");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
            }

        } while (opcao != 5);

        scanner.close();
    }
}
