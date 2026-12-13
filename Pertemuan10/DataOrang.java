package Pertemuan10;

class Orang {
    String nama;
    int umur;

    String info() {
        return "Nama: " + nama + ", Umur: " + umur;
    }
}
class Mahasiswa extends Orang {
    String npm;

    @Override
    String info() {
        return "Nama: " + nama + ", Umur: " + umur + ", NPM: " + npm;
    }
}
class Dosen extends Orang {
    String nidn;

    @Override
    String info() {
        return "Nama: " + nama + ", Umur: " + umur + ", NIDN: " + nidn;
    }
}
public class DataOrang {
    public static void main(String[] args) {
        Mahasiswa m = new Mahasiswa();
        m.nama = "Lily";
        m.umur = 20;
        m.npm = "5520124001";

        Dosen d = new Dosen();
        d.nama = "Valley";
        d.umur = 35;
        d.nidn = "0412345678";

        System.out.println("------Data Mahasiswa------");
        System.out.println(m.info());
        System.out.println("------Data Dosen------");
        System.out.println(d.info());
    }
}