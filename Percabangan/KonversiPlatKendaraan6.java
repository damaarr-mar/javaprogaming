import javax.swing.JOptionPane; // mengimpor kelas yang akan diperlukan untuk membaca input dari JOptionpane

public class KonversiPlatKendaraan6 {      // kelas yang akan dikerjakan 
    public static void main(String[] args) {         // kode awal untuk mengeksekusi sebuah program
        String platnomor = JOptionPane.showInputDialog("Inputkan kode plat nomer kendaraan");     // menginput platnomer dengan kode joptionpane dan shwoinputdialog 

        switch (platnomor) {     // switch merupakan variabel 
            case "P":     // variabel dengan nama teks case 
                System.out.println("Jember, Banyuwangi, Bondowoso, Situbondo");  // menyimpan data dan menghitung jumlah 
                break;  // untuk menngunci jawaban 
            case "N":        // variabel dengan nama teks case N
                System.out.println("Lumajang, Probolinggo, Pasuruan, Malang"); // menyimpan  data  dan menghitung jumlah 
                break;        // untuk menngunci jawaban
            case "L":                // // variabel dengan nama teks case
                System.out.println("Surabaya");  // menyimpan  data  dan menghitung jumlah 
                break;        // untuk mengunci jawaban
            default: // setingan semula 
                System.out.println("Yang Anda inputkan tidak tersedia dalam data kami");   // menghaslkan hasil dari inputan user
        }
    }
}              