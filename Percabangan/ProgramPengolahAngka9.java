import java.util.Scanner;   // jududl tugas 
import javax.swing.DefaultFocusManager;   // kode yang di pakai 

public class ProgramPengolahAngka9 {        // ini adalah awalan dalam mengcoding
    public static void main(String[] args) {   // kode yang di awal masukkan 
        Scanner input = new Scanner(System.in);  // menyecan 
        int angka1 = 0, angka2 = 0; // menghitung bilangan bulat 

        System.out.println("Pilihan menu:");  // menyimpan data dan menghitung jumlah 
        System.out.println("1. Penentuan Angka Terbesar");    // menyimpan data dan menghitung jumlah 
        System.out.println("2. Penentuan Angka Ganjil dan Genap");   // menyimpan data dan menghitung jumlah 
        System.out.println("Masukkan pilihan Anda: ");   // menyimpan data dan menghitung jumlah 
        int pilihanmenu = input.nextInt();   // menyimpan data dan menghitung jumlah 

        switch (pilihanmenu) {
            case 1: // ariabel dengan nama teks case 
                System.out.println("Inputkan Angka Pertama");  // menyimpan data dan menghitung jumlah 
                angka1 = input.nextInt();    // menentukan hasil bulatan


                System.out.println("Inputkan Angka Kedua: ");   // menyimpan data dan menghitung jumlah 
                angka2 = input.nextInt();   // menentukan hasil bulatan


                if (angka1 > angka2) {
                    System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);    // menyimpan data dan menghitung jumlah 
                 } else {   // mengunci kode
                    System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);     // menyimpan data dan menghitung jumlah 
                 }
                 break;  // untuk menngunci jawaban
            case 2:    //ariabel dengan nama teks case 
                System.out.println("Inputkan Angka Pertama: ");  // menyimpan data dan menghitung jumlah 
                angka1 = input.nextInt();  // menentukan hasil bulatan

                System.out.println("Inputkan Angka Kedua: ");  // menyimpan data dan menghitung jumlah 
                angka2 = input.nextInt();   // menentukan hasil bulatan

  
                if (angka1 % 2 == 0) {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");  // menyimpan data dan menghitung jumlah 
                } else {   // // mengunci kode
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");  // menyimpan data dan menghitung jumlah 
                }

                if (angka2 % 2 == 0 ) {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");  //menyimpan data dan menghitung jumlah 
                } else {  // mengunci kode
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");    // menyimpan data dan menghitung jumlah 
                }
                break;   // untuk menngunci jawaban
            default:  // setingan awal 
                System.out.println("Pilihan Anda tidak tersedia");   // menyimpan data dan menghitung jumlah 
        }
    }
}