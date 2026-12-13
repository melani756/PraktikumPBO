package Pertemuan10;

class Orang4 {
    protected String nama;
    protected int umur;


    String info() {
        return "Nama: " + nama + ", Umur: " + umur;
    }
}
class Mahasiswa4 extends Orang4 {
    String npm;

    @Override
    String info() {
        return "Nama: " + nama + ", Umur: " + umur + ", NPM: " + npm;
    }
}
class Dosen4 extends Orang4 {
    String nidn;

    @Override
    String info() {
        return "Nama: " + nama + ", Umur: " + umur + ", NIDN: " + nidn;
    }
}
public class Soal4 {
    public static void main(String[] args) {
        Mahasiswa4 m = new Mahasiswa4 ();
        m.nama = "Lily";
        m.umur = 20;
        m.npm = "5520124001";

        Dosen4 d = new Dosen4();
        d.nama = "Valley";
        d.umur = 35;
        d.nidn = "0412345678";

        System.out.println("------Data Mahasiswa------");
        System.out.println(m.info());
        System.out.println("------Data Dosen------");
        System.out.println(d.info());
    }
}