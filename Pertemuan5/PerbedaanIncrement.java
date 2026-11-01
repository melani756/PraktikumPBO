package Pertemuan5;

public class PerbedaanIncrement {
    public static void main(String[] args) {
        int i = 0;
        System.out.print(" ");
        while (i < 3) {
            System.out.print((i++) + " "); 
        }

        System.out.println();
        i = 0;
        System.out.print(" ");
        while (i < 3) {
            System.out.print((++i) + " "); 
        }
    }
}