import java.util.Scanner;

public class TesKerja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Tes Seleksi Kerja PT Makmur Jaya ===");

        System.out.print("Masukkan nilai tes pengetahuan (0-100): ");
        int tesPengetahuan = input.nextInt();

        System.out.print("Masukkan nilai tes iq (0-100): ");
        int tesIq = input.nextInt();

        System.out.print("Masukkan nilai psikotes (0-100): ");
        int psikotes = input.nextInt();

        System.out.print("Masukkan nilai tes kesehatan (0-100): ");
        int kesehatan = input.nextInt();

        String hasil = (tesPengetahuan >= 70 && tesIq >= 70 && psikotes >= 65 && kesehatan >= 60)
                ? "SELAMAT! Anda LOLOS seleksi kerja."
                : "Maaf, Anda TIDAK LOLOS seleksi kerja.";

        System.out.println("\nHasil Seleksi: " + hasil);
    }
}