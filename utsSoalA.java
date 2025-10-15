import java.util.Scanner;
public class utsSoalA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a;
        double b;
        double c;

        System.out.println("masukkan angka a");
        a = sc.nextDouble();
        System.out.println("masukkan angka b");
        b = sc.nextDouble();
        System.out.println("masukkan angka c");
        c = sc.nextDouble();
        double angkabesar = a;
        if (b > angkabesar) {
            angkabesar = b;
        }
        if (c > angkabesar) {
            angkabesar = c;
        }
         System.out.println();
        if (a == b && b == c) {
            System.out.println("angka sama besaf " + a);
        } else if ((a == angkabesar && b == angkabesar && c != angkabesar) ||
                   (a == angkabesar && c == angkabesar && b != angkabesar) ||
                   (b == angkabesar && c == angkabesar && a != angkabesar)) {
            System.out.print(" 2 angka sama besar nya dan nilainya sama ");
            if (a == angkabesar) System.out.print(a + " ");
            if (b == angkabesar && b != a) System.out.print(b + " ");
            if (c == angkabesar && c != a && c != b) System.out.print(c + " ");
        } else {
            System.out.println("Angka terbesar adalah: " + angkabesar);
        }
    }
}