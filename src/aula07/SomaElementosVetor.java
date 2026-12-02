package aula07;

public class SomaElementosVetor {
    public static void main(String[] args) {
        int[] vetorNumeros = {10, 20, 30, 40, 50};
        int somaTotal = 0;

        for (int i = 0; i < vetorNumeros.length; i++) {
            somaTotal += vetorNumeros[i];
        }

        System.out.println("Soma dos elementos: " + somaTotal);
    }
}
