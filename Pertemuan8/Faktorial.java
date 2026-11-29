package Pertemuan8;

class HitungFaktorial {
    private int angka;

    public HitungFaktorial(int angka) {
        this.angka = angka;
    }

    public long hitungFaktorial() {
        long hasil = 1;
        for (int i = 1; i <= angka; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class Faktorial {
    public static void main(String[] args) {
        HitungFaktorial f = new HitungFaktorial(7);
        System.out.println("Faktorial = " + f.hitungFaktorial());
    }
}