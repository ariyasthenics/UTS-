import java.util.Scanner;
public class utsSoalB {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double beratBadan;
        double tinggiBadan;
        System.out.println("masukkan berat badan =");
        beratBadan = sc.nextDouble();
        System.out.println("masukkan tinggi badan =");
        tinggiBadan = sc.nextDouble();
        double tinggmeter = tinggiBadan/100;
        double bmi = beratBadan / (tinggmeter *tinggmeter);
        System.out.println("BMI anda adalah " + bmi);
        if (bmi<=18.5) {
            System.out.println("Kurang berat badan");
            System.out.println("Resiko kesehatan =");
            System.out.println("Kekurangan gi, osteoporosis, penurunan sistem kekebalan tubuh");
        } else if (bmi<=25) {
            System.out.println("Berat badan normal");
            System.out.println("Resiko kesehatan =");
            System.out.println("Relatif rendah");
        } else if (bmi <=30) {
            System.out.println("Obesitas");
            System.out.println("Resiko kesehatan =");
            System.out.println("Risiko tinggi penyakit jantung, deabetes, tekanan darah tinggi masalah pernafasan dan beberapa kanker");
        }
    }
}