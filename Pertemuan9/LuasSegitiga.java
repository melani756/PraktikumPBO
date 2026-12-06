package Pertemuan9;

class BangunDatar {
    protected double alas;
    protected double tinggi;

    protected BangunDatar(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

class Segitiga extends BangunDatar {
    public Segitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    protected double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

public class LuasSegitiga {
    public static void main(String[] args) {
        Segitiga s = new Segitiga(10, 6);
        System.out.println("Alas: " + s.alas);
        System.out.println("Tinggi: " + s.tinggi);
        System.out.println("Luas Segitiga: " + s.hitungLuas());
    }
}