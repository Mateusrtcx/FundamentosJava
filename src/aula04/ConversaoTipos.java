package aula04;

public class ConversaoTipos {
    public static void main(String[] args) {
        float valorFloat = 150.75f;
        long valorLong = (long) valorFloat;
        double valorDouble = valorLong;

        System.out.println("Float: " + valorFloat);
        System.out.println("Long: " + valorLong);
        System.out.println("Double: " + valorDouble);
    }
}
