package Pertemuan6;
import java.util.Scanner;

public class PerulanganArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah elemen array integer: ");
        int n = scanner.nextInt();
        int[] age = new int[n];
        
        System.out.println("Masukkan nilai elemen array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            age[i] = scanner.nextInt();
        }
        
        System.out.println("\nMenampilkan array menggunakan For-Loop Standar:");
        for (int i = 0; i < age.length; i++) {
            System.out.println("Indeks ke-" + i + " = " + age[i]);
        }
        
        System.out.println("\n-----------------------------------");
        
        System.out.println("Menampilkan array menggunakan For-Each Loop:");
        for (int nilai : age) {
            System.out.println("Nilai: " + nilai);
        }
        
        scanner.close();
    }
}