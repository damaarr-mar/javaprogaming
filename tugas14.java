
import javax.swing.JOptionPane;


public class tugas14 {
    public static void main(String[] args) {
        int panjang = Integer.parseInt(JOptionPane.showInputDialog("Inputkan Panjang"));
        int lebar = Integer.parseInt(JOptionPane.showInputDialog("Inputkan Panjang"));

        int hasil = panjang * lebar;

        System.out.println("Luas persegi panjang = " + hasil);
    }
}
