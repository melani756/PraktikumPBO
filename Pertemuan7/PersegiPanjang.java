package pertemuan7;

import java.util.Scanner;

public class PersegiPanjang {
    public static void hitungKeliling(double p, double l) {
        double keliling = 2 * (p + l);
        System.out.println("Keliling persegi panjang adalah: " + keliling);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        double lebar = input.nextDouble();

        hitungKeliling(panjang, lebar);
    }
}