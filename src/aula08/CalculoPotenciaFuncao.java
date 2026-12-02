package aula08;

public class CalculoPotenciaFuncao {
    public static int calcularPotencia(int base, int expoente) {
        int resultado = 1;
        for (int i = 0; i < expoente; i++) {
            resultado *= base;
        }
        return resultado;
    }

    public static void main(String[] args) {
        int potencia = calcularPotencia(2, 3);
        System.out.println("Resultado da potência: " + potencia);
    }
}
