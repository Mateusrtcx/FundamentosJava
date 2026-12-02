package aula08;

public class VerificacaoParFuncao {
    public static boolean verificarPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {
        boolean ehPar = verificarPar(4);
        System.out.println("O número é par? " + ehPar);
    }
}
