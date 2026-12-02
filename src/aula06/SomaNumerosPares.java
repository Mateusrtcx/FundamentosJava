package aula06;

public class SomaNumerosPares {
    public static void main(String[] args) {
        int numeroAtual = 1;
        int somaPares = 0;

        while (numeroAtual <= 100) {
            if (numeroAtual % 2 == 0) {
                somaPares += numeroAtual;
            }
            numeroAtual++;
        }
        System.out.println("Soma dos números pares de 1 a 100: " + somaPares);
    }
}
