package Pertemuan8;

public class KonversiBiner {
    public static void main(String[] args) {
        Biner kb = new Biner(13);
        System.out.println("Biner = " + kb.keBiner());
    }
}

class Biner {
    private int desimal;

    public Biner(int desimal) {
        this.desimal = desimal;
    }

    public String keBiner() {
        if (desimal == 0) {
            return "0";
        }
        int temp = desimal;
        String biner = "";
        while (temp > 0) {
            int sisa = temp % 2;
            biner = sisa + biner;
            temp /= 2;
        }
        return biner;
    }
}



