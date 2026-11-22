package pertemuan7;


public class TebakTanggal {
    public static int prosesTanggalLahir(int bulan, int tanggal) {
        int hasilAkhir = (bulan * 100) + tanggal;
        return hasilAkhir;
    }
    
    public static void main(String[] args) {
        int bulanLahir = 5; 
        int tanggalLahir = 7;

        int hasil = prosesTanggalLahir(bulanLahir, tanggalLahir);

        System.out.println("Bulan lahir: " + bulanLahir);
        System.out.println("Tanggal lahir: " + tanggalLahir);
        System.out.println("Hasil akhir  = " + hasil);
    }
}