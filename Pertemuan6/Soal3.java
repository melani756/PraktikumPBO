package Pertemuan6;
import java.util.Scanner;
import java.util.Arrays;

public class Soal3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah elemen array: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
     
        System.out.println("Masukkan nilai elemennya:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            arr[i] = scanner.nextInt();
        }
        
        int max = arr[0], min = arr[0];
        int idxMax = 0, idxMin = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
                idxMax = i;
            }
            if (arr[i] < min) {
                min = arr[i];
                idxMin = i;
            }
        }
        System.out.println("\nNilai terbesar adalah " + max + " pada indeks ke-" + idxMax);
        System.out.println("Nilai terkecil adalah " + min + " pada indeks ke-" + idxMin);
        
        double jumlah = 0;
        for (int val : arr) {
            jumlah += val;
        }
        double rataRata = jumlah / n;
        System.out.println("Jumlah total elemen: " + jumlah);
        System.out.println("Nilai rata-rata: " + rataRata);

        int jumlahIndeksGanjil = 0;
        for (int i = 1; i < n; i += 2) {
            jumlahIndeksGanjil += arr[i];
        }
        System.out.println("Jumlah elemen berindeks ganjil: " + jumlahIndeksGanjil);
        
        int jumlahIndeksGenap = 0;
        for (int i = 0; i < n; i += 2) {
            jumlahIndeksGenap += arr[i];
        }
        System.out.println("Jumlah elemen berindeks genap: " + jumlahIndeksGenap);
        
        System.out.print("Hasil penjumlahan indeks genap (" + jumlahIndeksGenap + ") adalah bilangan: ");
        if (jumlahIndeksGenap % 2 == 0) {
            System.out.println("GENAP");
        } else {
            System.out.println("GANJIL");
        }
       
        Arrays.sort(arr);
        System.out.println("Array setelah diurutkan: " + Arrays.toString(arr));
        
        scanner.close();
    }
}