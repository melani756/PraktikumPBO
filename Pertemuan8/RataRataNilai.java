package Pertemuan8;


public class RataRataNilai {
    public static void main(String[] args) {
        ProsesRataRata proses = new ProsesRataRata();

        // Mengembalikan objek DataNilai dari method
        DataNilai objekNilai = proses.buatObjekNilai(80, 90, 75, 85);
        double rataRata = proses.hitungRataRata(objekNilai);

        System.out.println("Rata-rata nilai = " + rataRata);
    }
}

class DataNilai {
    private double[] nilai;

    public DataNilai(double[] nilai) {
        this.nilai = nilai;
    }

    public double[] getNilai() {
        return nilai;
    }
}

class ProsesRataRata {
    // Mengirimkan sejumlah nilai lewat constructor lalu mengembalikan objek DataNilai
    public DataNilai buatObjekNilai(double... daftarNilai) {
        return new DataNilai(daftarNilai);
    }

    public double hitungRataRata(DataNilai data) {
        double[] arr = data.getNilai();
        if (arr.length == 0) {
            return 0.0;
        }
        double total = 0.0;
        for (double n : arr) {
            total += n;
        }
        return total / arr.length;
    }
}

