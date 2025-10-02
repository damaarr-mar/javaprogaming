import java.util.Scanner;

class OperatorTernary_16 {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        System.out.println("Jawab pertanyaan dengan memasukkan (ya) atau (tidak)");
        System.out.println("apakah anda ingin bergabung ke pt ayam icikiwir");
        String a = input.next();
        System.out.println("apakah kamu siap dengan pekerjaan yang diberikan");
        String b = input.next();

        String hasil;

        // contoh operator ternary
        hasil = a.equals("ya") && b.equals("ya") ? "selamat kamu di terima...:)" : "Semangat bekerja";
        System.out.println(hasil);

        hasil = a.equals("tidak") && b.equals("tidak") ? "Maaf, kamu tidak diterima...:)" : "kapook" ;
        System.out.println(hasil);

    }
}