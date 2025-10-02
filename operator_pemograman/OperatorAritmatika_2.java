import java.io.*;    // digunakan untuk mengimpor semua kelas dari paket java.io termasuk BufferedReader dan InputStreamReader yang di gunakan untuk input dari keyboard

public class OperatorAritmatika_2 {     // mendefinisikan sebuah kelas publik dengan nama operatorAritmatika_2 
    public static void main(String[] args) throws IOException {    // metode utama(main) tempat eksekusi program di mulai throws Exception diperlukan karena readLine dari BufferReader
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));    // membuat objek BufferReader untuk membaca input dari pengguna lewat keyboard

        System.out.println("Inputkan nilai a: ");      // menampilkan hitungan layar pada Inputkan nilai a
        int a = Integer.parseInt(input.readLine());      // membaca input dan mengubah string menjadi integer

        System.out.println("Inputkan nilai b: ");       // menampilkan hitungan layar pada Inputkan nilai b
        int b = Integer.parseInt(input.readLine());        // membaca input dan mengubah string menjadi integer
        
        System.out.println("Inputkan nilai c: ");          // menampilkam hitungan layar pada Inputkan nilai c
        int c = Integer.parseInt(input.readLine());         // membaca input dan mengubah string menjadi integer

        int hasil = a + b * c;                               // menghitung hasil dari a + b + c
        System.out.println("\nMaka Hasil perhitungan = " + hasil);    // menampilkan hasil
    }
}
