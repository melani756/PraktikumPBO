package Pertemuan9;

class KategoriHewan {
    protected String kategori;

    public KategoriHewan(String kategori) {
        this.kategori = kategori;
    }

    public void tampilKategori() {
        System.out.println("- " + kategori);
    }
}

class KlasifikasiHewan extends KategoriHewan {
    private String contoh;

    public KlasifikasiHewan(String kategori, String contoh) {
        super(kategori);
        this.contoh = contoh;
    }

    public void tampilContoh() {
        System.out.println("- " + kategori + ": " + contoh);
    }
}

public class JenisHewan {
    public static void main(String[] args) {
        KlasifikasiHewan[] daftarHewan = {
            new KlasifikasiHewan("hewan berkaki dua", "kanguru, ayam, bebek, angsa"),
            new KlasifikasiHewan("hewan berkaki enam", "capung, nyamuk, kupu-kupu, semut"),
            new KlasifikasiHewan("hewan berkaki empat", "kucing, anjing, kuda, babi"),
            new KlasifikasiHewan("hewan berkaki delapan", "kepiting, belalang, laba-laba, kalajengking")
        };

        System.out.println("Macam-macam hewan:");
        for (KlasifikasiHewan h : daftarHewan) {
            h.tampilKategori();
        }

        System.out.println("Contoh hewan:");
        for (KlasifikasiHewan h : daftarHewan) {
            h.tampilContoh();
        }
    }
}