
import java.io.BufferedReader;       // mengimpor kelas yang diperlukan untuk membaca input dari pengguna dengan nama bufferreader
import java.io.IOException;        // mengimpor kelas yang di perlukan untuk membaca input dari pengguna dgn nama ieoception
import java.io.InputStreamReader; // mengimpor kelas yang di perlukan untuk membaca input dari pengguna dengan nama inputstreamreader

public class Penentuanhargacelana4 {   // deklarasi kelas utama dengan nama penentuanhargacelana
    public static void main(String[] args) throws IOException {  // metode main di titik awal mengeksekusi program
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));       // baris ini membuat objek bufferreader baru bernama input

        System.out.println("Merknya apa: ");    // mencetak teks "merknya apa" ke konsol
        String merk = input.readLine();   // string untuk menyimpan merek celana 

        int ukuran = 0;  // menghitung bilangan bulat
        int harga = 0;   //  bilangan bulat

        if (merk.equals("ABC")) {                // menyimpan teks 'abc' dalam pecahan percabangan
             System.out.println("Ukurannya apa: ");            // mencetak teks "Ukureannya apa" ke konsol 
            ukuran = Integer.parseInt(input.readLine());         // menghitung ukuran dari kode integer 

            if (ukuran >= 26 && ukuran <= 30) {               // if kode perpecahan dari percabangan
                harga = 160000;
            } else if (ukuran >= 31 && ukuran <= 34) {         // if kode perpecahan dari percabangan
                harga = 180000;
            }

                System.out.println("Merk: " + merk);               // menghitung hasil merk + merk
                System.out.println("Ukuran: " + ukuran);                  // menambah ukuran + ukuran 
                System.out.println("Harga: Rp. " + harga);                          // menambah harga + harga 
            } else if (merk.equals("DEF")) {
                System.out.println("Ukurannya apa: ");      // menghituung hasil dari ukuran
                ukuran = Integer.parseInt(input.readLine());       //  menginput nilai

            if (ukuran >= 26 && ukuran <=30) {           // mengimput nilai ukuran
                harga = 210000;
            } else if (ukuran >= 31 && ukuran <= 34) {   // mengimput nilai ukuran
                harga = 220000;
            }


                System.out.println("Merk: " + merk);    //  menambahkan Merk + merk
                System.out.println("Ukuran: " + ukuran);   // menambahkan ukuran + ukuran 
                System.out.println("Harga: " + harga);        // menambahkan harga + harga
            } else {
                System.out.println("Maaf, tidak ada merk yang anda inputkan");    // menghitung hasil
            }

    }
}
