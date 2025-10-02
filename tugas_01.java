import java.util.Scanner;

public class tugas_01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Inputkan Nama Lengkap: ");
        String nama = input.nextLine();

        System.out.println("Inputkan Usia: ");
        int usia = input.nextInt();

        System.out.println("Inputkan Kota: ");
        String kota = input.next();

        System.out.println("Inputkan Tinggi");
        Double tinggi = input.nextDouble();

        System.out.println("=========OUTPUT=========");
        System.out.println("Nama Lengkap: " + nama);
        System.out.println("Usia: " + usia);
        System.out.println("Kota: " + kota);
        System.out.println("Tinggi: " + tinggi);
    }
}
