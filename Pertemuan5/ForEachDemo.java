package Pertemuan5;

public class ForEachDemo {
    public static void main(String[] args) {
        int[] nilai = {75, 80, 85, 90, 95};

        System.out.print("Nilai dalam array: ");
        for (int x : nilai) {
            System.out.print(x + " ");
        }
    }
}