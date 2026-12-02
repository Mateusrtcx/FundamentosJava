package aula05;

import java.util.Scanner;

public class ClassificacaoProduto {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite o código do produto (1 - Eletrônicos, 2 - Alimentos, 3 - Vestuário): ");
        int codigoProduto = leitor.nextInt();

        switch (codigoProduto) {
            case 1:
                System.out.println("Categoria: Eletrônicos");
                break;
            case 2:
                System.out.println("Categoria: Alimentos");
                break;
            case 3:
                System.out.println("Categoria: Vestuário");
                break;
            default:
                System.out.println("Categoria desconhecida.");
        }
        leitor.close();
    }
}
