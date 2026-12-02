package aula02;

import java.util.ArrayList;
import java.util.Scanner;

class Tarefa {
    private String titulo;
    private boolean concluida;

    public Tarefa(String titulo) {
        this.titulo = titulo;
        this.concluida = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
}

public class GerenciadorTarefas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ArrayList<Tarefa> listaTarefas = new ArrayList<>();
        int opcao = 0;

        do {
            System.out.println("Gerenciador de Tarefas");
            System.out.println("1. Adicionar Tarefa");
            System.out.println("2. Listar Tarefas");
            System.out.println("3. Marcar Tarefa como Concluída");
            System.out.println("4. Remover Tarefa");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o nome da tarefa: ");
                    String nomeTarefa = leitor.nextLine();
                    listaTarefas.add(new Tarefa(nomeTarefa));
                    System.out.println("Tarefa adicionada com sucesso!");
                    break;
                case 2:
                    System.out.println("Lista de Tarefas:");
                    for (int i = 0; i < listaTarefas.size(); i++) {
                        Tarefa t = listaTarefas.get(i);
                        String status = t.isConcluida() ? "[Concluída]" : "[Pendente]";
                        System.out.println((i + 1) + ". " + t.getTitulo() + " " + status);
                    }
                    break;
                case 3:
                    System.out.print("Digite o número da tarefa para marcar como concluída: ");
                    int indiceConcluir = leitor.nextInt() - 1;
                    if (indiceConcluir >= 0 && indiceConcluir < listaTarefas.size()) {
                        Tarefa t = listaTarefas.get(indiceConcluir);
                        t.setConcluida(true);
                        System.out.println("Tarefa '" + t.getTitulo() + "' marcada como concluída.");
                    }
                    break;
                case 4:
                    System.out.print("Digite o número da tarefa para remover: ");
                    int indiceRemover = leitor.nextInt() - 1;
                    if (indiceRemover >= 0 && indiceRemover < listaTarefas.size()) {
                        listaTarefas.remove(indiceRemover);
                        System.out.println("Tarefa removida com sucesso!");
                    }
                    break;
                case 5:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 5);

        leitor.close();
    }
}
