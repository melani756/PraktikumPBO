package Pertemuan6;
import java.util.Scanner;

public class DataCampuran {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Object[] data = new Object[5];
        
        System.out.println("--- Masukkan Data Campuran ---");
        
        System.out.print("1. Masukkan angka bulat (Integer): ");
        data[0] = scanner.nextInt();
        
        System.out.print("2. Masukkan angka desimal (Double): ");
        data[1] = scanner.nextDouble();
        
        System.out.print("3. Masukkan satu karakter (Char): ");
        data[2] = scanner.next().charAt(0);
        
        scanner.nextLine();
        System.out.print("4. Masukkan sebuah kata/kalimat (String): ");
        data[3] = scanner.nextLine();
        
        System.out.print("5. Masukkan nilai kebenaran (Boolean true/false): ");
        data[4] = scanner.nextBoolean();
        
        System.out.println("\nMenampilkan isi data campuran yang telah diinput:");
        for (int i = 0; i < data.length; i++) {
            System.out.println("Indeks ke-" + i + " = " + data[i] + " (Tipe: " + data[i].getClass().getSimpleName() + ")");
        }
        
        scanner.close();
    }
}