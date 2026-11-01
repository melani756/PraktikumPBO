package Pertemuan5;

import java.util.Scanner;

public class TotalRataRata {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Masukkan jumlah bilangan yang ingin diinput: ");
        int n = s.nextInt();
        
        double total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            double angka = s.nextDouble();
            total += angka;
        }

        double rataRata = total / n;

        System.out.println("\nTotal jumlah bilangan: " + total);
        System.out.println("Rata-rata: " + rataRata);

    }
}