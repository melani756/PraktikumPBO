package Pertemuan7;

public class Kucing {
    //atrbt
    String nama;
    int umur;
    
    //mthd
    void bersuara() {
        System.out.println(nama + " mengeong: Meong!");
    }

    public static void main(String[] args) {
        Kucing k1 = new Kucing();
        k1.nama = "Mochi";
        k1.umur = 2;
        k1.bersuara();

        Kucing k2 = new Kucing();
        k2.nama = "Oyen";
        k2.umur = 1;
        k2.bersuara();
    }
}