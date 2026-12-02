package aula08;

public class MediaTresNotasFuncao {
    public static double calcularMedia(double notaUm, double notaDois, double notaTres) {
        return (notaUm + notaDois + notaTres) / 3.0;
    }

    public static void main(String[] args) {
        double mediaAlunos = calcularMedia(8.5, 7.0, 9.0);
        System.out.println("Média calculada: " + mediaAlunos);
    }
}
