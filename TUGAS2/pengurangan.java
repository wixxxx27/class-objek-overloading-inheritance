package TUGAS2;

public class pengurangan {
    public static void main(String[] args) {
        int x, y, z;
        x = 42;
        y = x--;
        System.out.println("Setelah y = x-- -> x = " + x + ", y = " + y);
        z = --x;
        System.out.println("Setelah z = --x -> x = " + x + ", z = " + z);
    }
}
