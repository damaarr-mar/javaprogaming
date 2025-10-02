import java.util.Scanner;     // Baris ini mengimpor kelas Scanner dari paket java.util. Kelas ini diperlukan untuk membaca input dari pengguna, seperti angka atau teks.


public class Konversinilai3 {    // ini adalah sebuah judul kelas yang akan di kwerjakan
    public static void main(String[] args) {        //  ini adalah awalan dalam mengcoding
        Scanner input = new Scanner(System.in);      // menyecan dan mengimputkan jumlah 

        System.out.println("Inputkan score angka: ");   // baris ini menampilkan inputan total dari hasil score angka
        int score = input.nextInt();   // medeklarasikan variabel yang bernama int untuk menghitung bilangan bulat dan menghitung nilai score

        String nilaihuruf;   // kode ini mendeklarasikan variabel nilaihuruf dengan tipe data string

        if (score >= 80 && score <= 100) {   // sebuah kode dari percabangan 
            nilaihuruf = "A";             // nilai yang akan di input
        } else if (score >= 71 && score <= 80) {    //  menandai blok kode yang akan di eksekusi jika if di atasnya bernilai sama dan if merupakan pecahan dari percabangan
            nilaihuruf = "B";
        } else if (score >= 51 && score <= 70) {   // menandai blok kode yang akan di eksekusi if pecahan dari percabangan
            nilaihuruf = "C";
        } else if (score >= 21 && score <= 50) {    // menandai blok kode yang akan di eksekusi, if pecahan dari percabangan 
            nilaihuruf = "D";          // variabel dengan huruf D
        } else {     // 
            nilaihuruf = "E";   // Variabel dengabn huruf E
        }

        System.out.println("Nilainya adalah " + nilaihuruf);     // menentukan hasil yang telah di input ole user
    }
}