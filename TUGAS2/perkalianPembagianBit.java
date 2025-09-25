package TUGAS2;

public class perkalianPembagianBit {
    public static int kaliDengan2(int x) {
        return x << 1; // x * 2
    }

    public static int bagiDengan2(int x) {
        return x >> 1; // x / 2
    }

    public static void main(String[] args) {
        int a = 7;
        int b = 10;
        System.out.println(a + " * 2 = " + kaliDengan2(a));
        System.out.println(b + " / 2 = " + bagiDengan2(b));
        System.out.println("-5 * 2 = " + kaliDengan2(-5));
        System.out.println("-5 / 2 = " + bagiDengan2(-5));
    }
}
