import java.util.Scanner;     // judul kelas 

public class AngkaGanjilGenap8 {    // awalan dalam mencoding
    public static void main(String[] args) {  // kode yang di awal masukkan 
        Scanner input = new Scanner(System.in);     // menyimpan data dan menghitung jumlah

        System.out.println("Inputkan Angka Pertama: ");    // menyimpan data dan menghitung jumlah  
        int angka1 = input.nextInt();   // menghitung bilangan bulat 

        System.out.println("Inputkan Nama Kedua: ");   // menyimpan data dan menghitung jumlah 
        int angka2 = input.nextInt();        // menghitung bilangan bulat

        if (angka1 % 2 == 0 ) { // sebuah kode dari percabangan 
            System.out.println("Angka Pertama: " + angka1 + " adalah BILANGAN GENAP");    // menyimpan data dan menghitung jumlah
        } else {  // mengunci sebuah kode
            System.out.println("Angka Pertama: " + angka2 + " adalah BILANGAN GANJIL");   //  menyimpan data dan menghitung jumlah
        }
    }
}