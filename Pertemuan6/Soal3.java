package Pertemuan6;
import java.util.Arrays;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        System.out.print("Masukkan jumlah elemen array: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Masukkan " + n + " nilai elemen:");
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            arr[i] = scanner.nextInt();
        }
        
        int max = arr[0], min = arr[0];
        int maxIdx = 0, minIdx = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
                maxIdx = i;
            }
            if (arr[i] < min) {
                min = arr[i];
                minIdx = i;
            }
        }
        System.out.println("\n---  Nilai Terbesar & Terkecil ---");
        System.out.println("Nilai terbesar adalah " + max + " pada indeks ke-" + maxIdx);
        System.out.println("Nilai terkecil adalah " + min + " pada indeks ke-" + minIdx);

        int total = 0;
        for (int i = 0; i < n; i++) {
            total += arr[i];
        }
        double rataRata = (double) total / n;
        System.out.println("\n--- Jumlah & Rata-rata ---");
        System.out.println("Jumlah total elemen: " + total);
        System.out.println("Nilai rata-rata: " + rataRata);
        
        int jumlahIndeksGenap = 0;
        for (int i = 0; i < n; i += 2) { 
            jumlahIndeksGenap += arr[i];
        }
        System.out.println("\n--- Jumlah Elemen Berindeks Genap  ---");
        System.out.println("Total penjumlahan elemen pada indeks genap: " + jumlahIndeksGenap);
        
        System.out.println("\n--- Cek Ganjil/Genap Hasil Penjumlahan ---");
        if (jumlahIndeksGenap % 2 == 0) {
            System.out.println("Hasil penjumlahan (" + jumlahIndeksGenap + ") adalah bilangan GENAP.");
        } else {
            System.out.println("Hasil penjumlahan (" + jumlahIndeksGenap + ") adalah bilangan GANJIL.");
        }
        
        Arrays.sort(arr);
        System.out.println("\n--- Urutan Elemen Array ---");
        System.out.println("Array setelah diurutkan (ascending): " + Arrays.toString(arr));
        
        scanner.close();
    }
}