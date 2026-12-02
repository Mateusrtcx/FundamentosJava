package aula02;

import java.util.ArrayList;
import java.util.Scanner;

class Produto {
    private String nome;
    private int quantidade;

    public Produto(String nome, int quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}

public class ControleEstoque {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ArrayList<Produto> estoque = new ArrayList<>();
        int opcao = 0;

        do {
            System.out.println("Controle de Estoque");
            System.out.println("1. Cadastrar Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Atualizar Quantidade");
            System.out.println("4. Remover Produto");
            System.out.println("5. Buscar Produto");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome do produto: ");
                    String nome = leitor.nextLine();
                    System.out.print("Digite a quantidade: ");
                    int qtd = leitor.nextInt();
                    estoque.add(new Produto(nome, qtd));
                    System.out.println("Produto cadastrado com sucesso!");
                    break;
                case 2:
                    System.out.println("Lista de Produtos:");
                    for (int i = 0; i < estoque.size(); i++) {
                        Produto p = estoque.get(i);
                        System.out.println((i + 1) + ". Nome: " + p.getNome() + " | Quantidade: " + p.getQuantidade());
                    }
                    break;
                case 3:
                    System.out.print("Digite o nome do produto para atualizar: ");
                    String nomeBusca = leitor.nextLine();
                    boolean encontrado = false;
                    for (Produto p : estoque) {
                        if (p.getNome().equalsIgnoreCase(nomeBusca)) {
                            System.out.print("Digite a nova quantidade: ");
                            p.setQuantidade(leitor.nextInt());
                            System.out.println("Quantidade atualizada com sucesso!");
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Produto não encontrado.");
                    }
                    break;
                case 4:
                    System.out.print("Digite o nome do produto para remover: ");
                    String nomeRemover = leitor.nextLine();
                    estoque.removeIf(p -> p.getNome().equalsIgnoreCase(nomeRemover));
                    System.out.println("Operação realizada com sucesso.");
                    break;
                case 5:
                    System.out.print("Digite o nome do produto para buscar: ");
                    String nomePesquisa = leitor.nextLine();
                    for (Produto p : estoque) {
                        if (p.getNome().equalsIgnoreCase(nomePesquisa)) {
                            System.out.println("Produto encontrado:");
                            System.out.println("Nome: " + p.getNome() + " | Quantidade: " + p.getQuantidade());
                            break;
                        }
                    }
                    break;
                case 6:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 6);

        leitor.close();
    }
}
