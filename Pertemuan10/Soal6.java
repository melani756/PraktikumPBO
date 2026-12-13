package Pertemuan10;

abstract class Orang6 {
    protected String nama;
    protected int umur;

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public int getUmur() { return umur; }
    public void setUmur(int umur) { this.umur = umur; }

    abstract String info();
}
class Mahasiswa6 extends Orang6 {
    String npm;

    @Override
    String info() {
        return "Nama: " + getNama() + ", Umur: " + getUmur() + ", NPM: " + npm;
    }
}
class Dosen6 extends Orang6 {
    String nidn;

    @Override
    String info() {
        return "Nama: " + getNama() + ", Umur: " + getUmur() + ", NIDN: " + nidn;
    }
}
public class Soal6 {
    public static void main(String[] args) {
        Mahasiswa6 m = new Mahasiswa6();
        m.setNama("Lily");
        m.setUmur(20);
        m.npm = "5520124001";

        Dosen6 d = new Dosen6();
        d.setNama("Valley");
        d.setUmur(35);
        d.nidn = "0412345678";

        System.out.println("== Data Mahasiswa ==");
        System.out.println(m.info());
        System.out.println("== Data Dosen ==");
        System.out.println(d.info());
    }
}
