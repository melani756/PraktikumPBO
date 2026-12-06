package Pertemuan9;

class ProdukLanjutan {
    protected String judul;
    protected String penulis;

    public ProdukLanjutan(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return judul + " | " + penulis;
    }
}

class KomikLanjutan extends ProdukLanjutan {
    private int jumlahHalaman;

    public KomikLanjutan(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik : " + judul + " - " + penulis + " (" + jumlahHalaman + " Halaman)";
    }
}

class GamesLanjutan extends ProdukLanjutan {
    private int waktuMain;

    public GamesLanjutan(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Games : " + judul + " - " + penulis + " (~" + waktuMain + " Jam)";
    }
}

public class Soal6 {
    public static void main(String[] args) {
        KomikLanjutan komik = new KomikLanjutan(192, "One Piece", "Eiichiro Oda");
        GamesLanjutan game = new GamesLanjutan(80, "Elden Ring", "Hidetaka Miyazaki");

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
