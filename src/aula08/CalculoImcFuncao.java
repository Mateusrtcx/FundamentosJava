package aula08;

public class CalculoImcFuncao {
    public static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    public static void main(String[] args) {
        double imc = calcularIMC(70.0, 1.75);
        System.out.println("IMC calculado: " + imc);
    }
}
