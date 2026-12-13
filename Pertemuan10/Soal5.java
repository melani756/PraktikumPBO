package Pertemuan10;

class Orang5 {
    protected String nama;
    protected int umur;

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public int getUmur() { return umur; }
    public void setUmur(int umur) { this.umur = umur; }

    String info() {
        return "Nama: " + getNama() + ", Umur: " + getUmur();
    }
}
class Mahasiswa5 extends Orang5 {
    String npm;

    @Override
    String info() {
        return "Nama: " + getNama() + ", Umur: " + getUmur() + ", NPM: " + npm;
    }
}
class Dosen5 extends Orang5 {
    String nidn;

    @Override
    String info() {
        return "Nama: " + getNama() + ", Umur: " + getUmur() + ", NIDN: " + nidn;
    }
}
public class Soal5 {
    public static void main(String[] args) {
        Mahasiswa5 m = new Mahasiswa5();
        m.setNama("Lily");
        m.setUmur(20);
        m.npm = "5520124001";

        Dosen5 d = new Dosen5();
        d.setNama("Valley");
        d.setUmur(35);
        d.nidn = "0412345678";

        System.out.println("------Data Mahasiswa------");
        System.out.println(m.info());
        System.out.println("------Data Dosen------");
        System.out.println(d.info());
    }
}