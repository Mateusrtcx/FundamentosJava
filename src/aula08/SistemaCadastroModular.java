package aula08;

import java.util.Scanner;

public class SistemaCadastroModular {
    public static void cadastrarUsuario(String[][] matriz, int linha, Scanner leitor) {
        System.out.print("ID: ");
        matriz[linha][0] = leitor.nextLine();
        System.out.print("Nome: ");
        matriz[linha][1] = leitor.nextLine();
        System.out.print("E-mail: ");
        matriz[linha][2] = leitor.nextLine();
        System.out.print("Telefone: ");
        matriz[linha][3] = leitor.nextLine();
        System.out.println("Usuário cadastrado com sucesso!");
    }

    public static void consultarUsuarios(String[][] matriz, int totalCadastrados) {
        System.out.println("\nLista de Usuários:");
        for (int i = 0; i <= totalCadastrados; i++) {
            System.out.println(matriz[i][0] + " | " + matriz[i][1] + " | " + matriz[i][2] + " | " + matriz[i][3]);
        }
    }

    public static void atualizarUsuario(String[][] matriz, int totalCadastrados, Scanner leitor) {
        System.out.print("Digite o ID do usuário que deseja atualizar: ");
        String idBusca = leitor.nextLine();
        boolean encontrado = false;

        for (int i = 1; i <= totalCadastrados; i++) {
            if (matriz[i][0].equals(idBusca)) {
                System.out.print("Novo Nome: ");
                matriz[i][1] = leitor.nextLine();
                System.out.print("Novo E-mail: ");
                matriz[i][2] = leitor.nextLine();
                System.out.print("Novo Telefone: ");
                matriz[i][3] = leitor.nextLine();
                System.out.println("Usuário atualizado com sucesso!");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Usuário não encontrado.");
        }
    }

    public static void deletarUsuario(String[][] matriz, int totalCadastrados, Scanner leitor) {
        System.out.print("Digite o ID do usuário que deseja deletar: ");
        String idBusca = leitor.nextLine();
        boolean encontrado = false;

        for (int i = 1; i <= totalCadastrados; i++) {
            if (matriz[i][0].equals(idBusca)) {
                matriz[i][0] = "";
                matriz[i][1] = "";
                matriz[i][2] = "";
                matriz[i][3] = "";
                System.out.println("Usuário deletado com sucesso!");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Usuário não encontrado.");
        }
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String[][] matrizUsuarios = new String[10][4];
        matrizUsuarios[0][0] = "ID";
        matrizUsuarios[0][1] = "Nome";
        matrizUsuarios[0][2] = "E-mail";
        matrizUsuarios[0][3] = "Telefone";
        int totalCadastrados = 0;
        int opcao = 0;

        do {
            System.out.println("\nSistema de Cadastro");
            System.out.println("1. Cadastrar Usuário");
            System.out.println("2. Consultar Usuários");
            System.out.println("3. Atualizar Usuário");
            System.out.println("4. Deletar Usuário");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {
                case 1:
                    if (totalCadastrados < 9) {
                        totalCadastrados++;
                        cadastrarUsuario(matrizUsuarios, totalCadastrados, leitor);
                    } else {
                        System.out.println("Limite de cadastros atingido.");
                    }
                    break;
                case 2:
                    consultarUsuarios(matrizUsuarios, totalCadastrados);
                    break;
                case 3:
                    atualizarUsuario(matrizUsuarios, totalCadastrados, leitor);
                    break;
                case 4:
                    deletarUsuario(matrizUsuarios, totalCadastrados, leitor);
                    break;
                case 5:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 5);

        leitor.close();
    }
}
