package aula08;

public class MaiorDeTresNumeros {
    public static int maiorNumero(int primeiro, int segundo, int terceiro) {
        int maior = primeiro;
        if (segundo > maior) {
            maior = segundo;
        }
        if (terceiro > maior) {
            maior = terceiro;
        }
        return maior;
    }

    public static void main(String[] args) {
        int maior = maiorNumero(10, 25, 15);
        System.out.println("O maior número é: " + maior);
    }
}
