package Pertemuan6;
public class VariasiArray{
    public static void main(String[] args) {
      
        int[] a;
        a = new int[3];
        a[0] = 10;
        a[1] = 20;
        a[2] = 30;

       
        int[] b = {1, 2, 3, 4, 5};

     
        int[] c = new int[]{7, 8, 9};

        System.out.println("Variasi 1 : " + a[0] + ", " + a[1] + ", " + a[2]);
        System.out.print("Variasi 2 : ");
        for (int x : b) System.out.print(x + " ");
        System.out.print("\nVariasi 3 : ");
        for (int x : c) System.out.print(x + " ");
        System.out.println();
    }
}