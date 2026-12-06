package Pertemuan9;

class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends Hewan {
    public Kucing(String nama) {
        super(nama);
    }

    public String display() {
        return nama;
    }
}

public class Animals {
    public static void main(String[] args) {
        Kucing kucing = new Kucing("Jecko");
        System.out.println("Nama hewan: " + kucing.display());
        kucing.makan();
    }
}
