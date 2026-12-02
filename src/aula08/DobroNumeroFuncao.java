package aula08;

public class DobroNumeroFuncao {
    public static int dobrar(int numero) {
        return numero * 2;
    }

    public static void main(String[] args) {
        int resultadoDobro = dobrar(15);
        System.out.println("Dobro: " + resultadoDobro);
    }
}
