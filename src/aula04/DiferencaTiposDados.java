package aula04;

public class DiferencaTiposDados {
    public static void main(String[] args) {
        short valorShort = 50;
        int valorInt = valorShort;
        byte valorByte = (byte) valorShort;

        System.out.println("Short: " + valorShort);
        System.out.println("Int: " + valorInt);
        System.out.println("Byte: " + valorByte);
    }
}
