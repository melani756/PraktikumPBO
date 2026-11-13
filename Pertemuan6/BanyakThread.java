package Pertemuan6;
import java.util.Scanner;

class CustomThread extends Thread {
    private int threadId;

    public CustomThread(int id) {
        this.threadId = id;
    }

    @Override
    public void run() {
        System.out.println("Thread ke-" + threadId + " sedang berjalan.");
    }
}

public class BanyakThread {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah thread yang ingin dibuat: ");
        int jumlahThread = scanner.nextInt();
        
        System.out.println("\nMemulai pembuatan " + jumlahThread + " thread:");
        for (int i = 1; i <= jumlahThread; i++) {
            CustomThread thread = new CustomThread(i);
            thread.start();
        }
        
        scanner.close();
    }
}