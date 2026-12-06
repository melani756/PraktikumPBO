package Pertemuan9;


class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return judul + " | " + penulis;
    }
}

class Komik extends Produk {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public String getInfoProduk() {
        return "Komik : " + judul + " - " + penulis;
    }
}

class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    public String getInfoProduk() {
        return "Games : " + judul + " - " + penulis;
    }
}

public class Soal5 {
    public static void main(String[] args) {
        Komik komik1 = new Komik("Naruto", "Masashi Kishimoto");
        Games game1 = new Games("Elden Ring", "From Software");

        System.out.println(komik1.getInfoProduk());
        System.out.println(game1.getInfoProduk());
    }
}