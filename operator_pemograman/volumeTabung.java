import java.util.Scanner;

public class volumeTabung{
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.print("Inputkan jarijari: ");
        Double jarijari = input.nextDouble();
        
        System.out.print("Inputkan tinggi tabung: ");
        Double tinggi = input.nextDouble();

        Double volumeTabung = 2 * 3.14 * jarijari * jarijari * tinggi;
        System.out.println("\nMaka volumeTabung " + volumeTabung);
    }
}
