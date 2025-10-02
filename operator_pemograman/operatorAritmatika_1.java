
import java.util.Scanner;aris
// mengimpor class scanner dari pustaka java untuk membaca input dari pengguna 
public class operatorAritmatika_1 {  // mendefinisikan kelas utama dengan nama operatorAritmatika_1
    public static void main(String[] args) {      // metode utama yang akan di eksekusi saat program di jalankan
        Scanner input = new Scanner (System.in);    // membuat objek scanner bernama input untuk membaca data dari keyboard

        System.out.println("Inputkan alas: ");     // menampilkan perhitungan layar pada alas 
        int alas = input.nextInt();              // membaca nilai integer dari input dan menyimpannya sebagai alas      

        System.out.println("Inputkan tinggi: ");    // menampilkan perhitungan layar pada tinggi 
        int tinggi = input.nextInt();                 // membaca nilai integer dari input dan menyimpannya sebagai tinggi
         
        double luasSegitiga = 0.5 * (alas * tinggi);      // menghitung luas segitiga dengan rumus alas * tinggi 
        System.out.println("\nMaka Luas Segitiga = " + luasSegitiga);   // menampilkan perhitungan layar pada luas segitiga 
    }
}
