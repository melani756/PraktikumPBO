package pertemuan6;
import java.util.Arrays;

public class DataCampuran {
    public static void main(String[] args) {

    Object[] data = {19, 0.2, 'C', "Java", true};
    System.out.println(Arrays.toString(data));
      
        System.out.println("Menampilkan data campuran dalam array:");
        for (int i = 0; i < data.length; i++) {
            System.out.println("Elemen ke-" + i + " = " + data[i]);
        }
    }
}