package Pertemuan5;

public class PolaBintang {
    public static void main(String[] args) {
        
        System.out.println("Half Triangle");
        int nHalf = 5;

        for (int i = 1; i <= nHalf; i++) {
            
            for (int s = 1; s <= nHalf - i; s++) {
                System.out.print(" ");
            }
            
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println(); 

       
        System.out.println("Full Triangle");
        int nFull = 3; 

        for (int i = 1; i <= nFull; i++) {
            
            for (int s = 1; s <= nFull - i; s++) {
                System.out.print(" ");
            }
          
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = nFull - 1; i >= 1; i--) {
         
            for (int s = 1; s <= nFull - i; s++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}