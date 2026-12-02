package aula04;

public class OperadoresLogicosBasicos {
    public static void main(String[] args) {
        boolean condicaoUm = true;
        boolean condicaoDois = false;
        boolean condicaoTres = true;

        boolean resultadoAnd = condicaoUm && condicaoTres;
        boolean resultadoOr = condicaoDois || condicaoTres;

        System.out.println("Resultado AND: " + resultadoAnd);
        System.out.println("Resultado OR: " + resultadoOr);
    }
}
