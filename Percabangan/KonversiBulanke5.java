import java.nio.file.SecureDirectoryStream; // mengimpor sebuah kelas dengan nama securedirectionstream
import java.util.Scanner;         // judul kelas 

public class KonversiBulanke5 {    // awalan dalam mencoding
    public static void main(String[] args) {     //  kode yang di awal masukkan 
        Scanner input = new Scanner(System.in);      // merupakan hasil yang di inputkan 

        System.out.println("Inputkan angka hari: ");   // Hasil inputan teks inputkan angka hari
        int angkahari = input.nextInt();  // int untuk menghitung bilangan bulat

        switch (angkahari) {  // // switch merupakan variabel 
            case 1:       // variabel dengan nama teks case1
                 System.out.println("Hari Minggu");   // menyimpan data dan menghitung jumlah
                 break;     // // untuk menngunci jawaban
            case 2:       // variabel dengan nama teks case 2
                 System.out.println("Hari Senin");   // menyimpan data dan menghitung jumlah
                 break;     // // untuk menngunci jawaban
            case 3:        // variabel dengan nama teks case 3
                 System.out.println("Hari Selasa");     // menyimpan data dan menghitung jumlah
                 break;           // // untuk menngunci jawaban
            case 4:                  // variabel dengan nama teks case4
                 System.out.println("Hari Rabu");     //  menyimpan data dan menghitung jumlah
                 break;              // // untuk menngunci jawaban
            case 5:             // variabel dengan nama teks case 5
                 System.out.println("Hari Kamis");        // menyimpan data dan menghitung jumlah
                 break;              // // untuk menngunci jawaban
            case 6:       // variabel dengan nama teks case 6
                 System.out.println("Hari Jum\'at ");            // menyimpan data dan menghitung jumlah
                 break;            // // untuk menngunci jawaban
            case 7:       // variabel dengan nama teks case7
                 System.out.println("Hari Sabtu");      // menyimpan data dan menghitung jumlah
                 break;              // // untuk menngunci jawaban
            default:   // setingan semula 
                 System.out.println("Angka yang anda inputkan tidak tersedia");   // menyimpan data dan menghitung jumlah
        }
    }
}