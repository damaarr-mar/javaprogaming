import java.io.*;

public class tugas_02 {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Inputkan Nama Sekolah: ");
        String namaSekolah = input.readLine();

        System.out.print("Inputkan Jarak Rumah Ke Sekolah: ");
        Double Jarak = Double.parseDouble(input.readLine());

        System.out.print("Input Kode Plat Nomor: ");
        char plat = input.readLine().charAt(0);

        System.out.print("Inputkan anak ke berapa: ");
        int anak = Integer.parseInt(input.readLine());

        System.out.println("============ OUTPUT ===========");
        System.out.println("Nama Sekolah: " + namaSekolah);
        System.out.println("Jarak Ke Sekolah: " + Jarak);
        System.out.println("Kode Plat Kendaraan: " + plat);
        System.out.println("Anak Ke: " + anak);
    }
}
