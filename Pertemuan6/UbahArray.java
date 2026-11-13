package Pertemuan6;
public class UbahArray {
    public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};
        
        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Toyota"; 
            }
        }
        
        System.out.println("Nilai indeks yang telah diubah: " + mobil[1]);
    }
}