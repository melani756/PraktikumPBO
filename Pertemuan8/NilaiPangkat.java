package Pertemuan8;

class Pangkat {
    private int angka;
    private int pangkat;

    public Pangkat(int angka, int pangkat) {
        this.angka = angka;
        this.pangkat = pangkat;
    }

    public long hitungPangkat() {
        long hasil = 1;
        for (int i = 1; i <= pangkat; i++) {
            hasil *= angka;
        }
        return hasil;
    }
}

public class NilaiPangkat {
    public static void main(String[] args) {
        Pangkat p = new Pangkat(7, 5);
        System.out.println("Hasil pangkat = " + p.hitungPangkat());
    }
}


   
