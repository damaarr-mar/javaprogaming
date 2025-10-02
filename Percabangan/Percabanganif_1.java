import java.util.Scanner;     // Baris ini mengimpor kelas Scanner dari paket java.util. Kelas ini diperlukan untuk membaca input dari pengguna, seperti angka atau teks.

public class Percabanganif_1 {     // ini adalah sebuah judul kelas yang akan di kwerjakan
    public static void main(String[] args) {       // ini adalah awalan dalam mengcoding
        Scanner input = new Scanner(System.in);    // menyecan dan mengimputkan jumlah 
        int belanja;     // medeklarasikan variabel yang bernama int untuk menghitung bilangan bulat

        System.out.println("Inputkan total belanja Anda: ");   // baris ini menampilkan inputan total dari hasil belanja
        belanja = input.nextInt();      // baris ini menunngu user untuk memasukkan nilai bilangan bulat

        if (belanja >= 500000) {                     // if merupakan sebuah kode dari percabangan
            System.out.println("Selamat1 Anada mendapatkan hadiah gantungan kunci");          // menentukan hasil yang sudah di input oleh user jika kondisi salah baris ini akan di lewati 
    }       
}
}