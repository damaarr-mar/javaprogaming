import javax.swing.JOptionPane;

public class TugasHuma {
    public static void main(String[] args) {
        // Input nilai rapor 
        String nilaiInput = JOptionPane.showInputDialog("Masukkan Nilai Rapot: ");
        int nilai = Integer.parseInt(nilaiInput);

        // input umur
        String umurInput = JOptionPane.showInputDialog("Masukkan umur");
        int umur = Integer.parseInt(umurInput);

        // seleksi berdasarkan aturan 
        boolean lulus = (nilai >= 78) && (umur >= 15);

        // output hasil 
        JOptionPane.showMessageDialog(null, "Inputkan: " + lulus);
    }
}



        
    

