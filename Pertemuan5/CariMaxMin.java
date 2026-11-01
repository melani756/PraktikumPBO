package Pertemuan5;

import java.util.Scanner;

public class CariMaxMin {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = 10;
        int angka, max = 0, min = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            angka = s.nextInt();

            if (i == 1) {
                max = angka;
                min = angka;
            } else {
                if (angka > max) max = angka;
                if (angka < min) min = angka;
            }
        }

        System.out.println("\nBilangan terbesar adalah: " + max);
        System.out.println("Bilangan terkecil adalah: " + min);

    }
}