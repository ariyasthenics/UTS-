import java.util.Scanner;

public class utsSoalC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int kinerja;
        double lamaKerja;
        double gajipokok;
        String sertifikas;
        double bonus = 0;

        System.out.print("Masukkan nilai kinerja : ");
        kinerja = sc.nextInt();
        System.out.print("berapa tahun anda bekerja : ");
        lamaKerja = sc.nextDouble();
        System.out.print("Masukkan gaji pokok : ");
        gajipokok = sc.nextDouble();
        System.out.print("punya sertifikasi profesional? (ya/tidak): ");
        sertifikas = sc.next();

        if (kinerja < 70) {
            bonus = 0;
        } 
        else if (kinerja >= 70 && kinerja < 90) {
            if (lamaKerja < 2) {
                bonus = 0.01 * gajipokok;
                
            } else if (lamaKerja < 5) {
                bonus = 0.03 * gajipokok;
            } else {
                bonus = 0.05 * gajipokok;
            }
        } 
        else { 
            if (lamaKerja < 2) {
                bonus = 0.02 * gajipokok;
            } else if (lamaKerja < 5) {
                bonus = 0.04 * gajipokok;
            } else {
                bonus = 0.07 * gajipokok;
            }
        }
        if (kinerja >= 70 && sertifikas.equalsIgnoreCase("ya")) {
            bonus += 500000;
        }
        System.out.println("Total Bonus     : Rp" + bonus);
    }
}