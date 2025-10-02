import java.util.Scanner;  // Baris ini mengimpor kelas Scanner dari paket java.util. Kelas ini diperlukan untuk membaca input dari pengguna, seperti angka atau teks.

public class Percabanganif2 {   // ini adalah sebuah judul kelas yang akan di kwerjakan

    public static void main(String[] args) {    // ini adalah awalan dalam mengcoding
        Scanner input = new Scanner (System.in); //  menyecan dan mengimputkan jumlah 
        int belanja;  // medeklarasikan variabel yang bernama int untuk menghitung bilangan bulat


        System.out.println("Inputkan total belanja Anda: ");   // perintah ini digunakan agar kursor tetap berada di baris yang sama 
        belanja = input.nextInt();      // Metode nextInt dari objek input akan mengngambil nilai yang di ketik oleh user

        if (belanja >= 500000) {       // program akan mengecek kodisi di dalam kurung, jika kondisi ini benar kode di dalam blok akan dieksekusi
            System.out.println("Selamat! Anda mendapatkan hadiah gantungan kunci");   // bernilai benar ini akan di cetak kekonsol 
        } else {       // mengunci sebuah kode 
            int selisihbelanja = 500000 - belanja;     // baris ini menghitung hasil dari selisisih 500000
            System.out.println("Belanja anda kurang dari Rp. 500.000"); // ini adalah kode pemberithuan awal
            System.out.println("Silahkan tambah lagi belanjanya senilai Rp. " + selisihbelanja);  // kode ini menunjukkan selisih uang yang harus di tambahkan
            System.out.println("Agar bisa mendapatkan bonus gantungan kunci");   // menentukan hasil yang sudah di input oleh user jika kondisi salah baris ini akan di lewati 
        }
    }
}