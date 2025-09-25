package TUGAS2;

public class pengurangan2 {
    public static void main(String[] args) {
        int w, x, y, z;
        x = 5; w = 5;
        y = 8 - x--;
        System.out.println("Setelah y = 8 - x-- -> x = " + x + ", y = " + y + ", w = " + w);
        z = 8 - --w;
        System.out.println("Setelah z = 8 - --w -> w = " + w + ", z = " + z);
    }
}
