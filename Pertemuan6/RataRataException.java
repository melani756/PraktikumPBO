package Pertemuan6;
import java.util.Scanner;
import java.util.InputMismatchException;

public class RataRataException {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah bilangan yang ingin dirata-ratakan: ");
        try {
            int n = scanner.nextInt();
            double[] bilangan = new double[n];
            double total = 0;
            
            for (int i = 0; i < n; i++) {
                boolean valid = false;
                while (!valid) {
                    try {
                        System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
                        bilangan[i] = scanner.nextDouble();
                        total += bilangan[i];
                        valid = true;
                    } catch (InputMismatchException e) {
                        System.out.println("[Kesalahan] Yang Anda masukkan bukan angka! Silakan coba lagi.");
                        scanner.next();
                    }
                }
            }
            
            double rataRata = total / n;
            System.out.println("\nTotal keseluruhan: " + total);
            System.out.println("Nilai rata-rata: " + rataRata);
            
        } catch (InputMismatchException e) {
            System.out.println("[Kesalahan] Input jumlah elemen harus berupa bilangan bulat!");
        }
        
        scanner.close();
    }
}