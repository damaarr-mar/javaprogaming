import java.util.Scanner;       // // judul kelas 

public class AngkaTerbesar7 {          // awalan dalam mencoding (kelas)
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);   // menyimpan data dan menghitung jumlah    

        System.out.println("Inputkan Angka Pertama: ");    // menyimpan data dan menghitung jumlah   
        int angka1 = input.nextInt();   //  medeklarasikan variabel yang bernama int untuk menghitung bilangan bulat


        System.out.println("Inputkan Angka Kedua");  // inputkan dari angka 
        int angka2 = input.nextInt();          //  medeklarasikan variabel yang bernama int untuk menghitung bilangan bulat


        if (angka1 > angka2) {
            System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);           // menghitung sebuah hasil dari angka1 + angka
        } else {
            System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);           // menghitung sebuah hasil dari angka2 + angka 2
        }
    }
}