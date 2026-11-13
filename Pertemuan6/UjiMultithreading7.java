package Pertemuan6;
class ThreadBaru extends Thread {
    @Override
    public void run() {
        System.out.println("Thread anak sedang berjalan (titik entri method run).");
        for (int i = 1; i <= 3; i++) {
            System.out.println("Proses dari Thread anak ke-" + i);
        }
    }
}

public class UjiMultithreading7 {
    public static void main(String[] args) {
        System.out.println("Thread utama (main) dimulai.");
        ThreadBaru t1 = new ThreadBaru();
        t1.start();
        System.out.println("Thread utama (main) selesai.");
    }
}