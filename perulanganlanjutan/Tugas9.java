package perulanganlanjutan;

import java.util.Scanner;

public class Tugas9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Input: ");
        int n = input.nextInt();

        System.out.println("Output: ");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.println("* ");
            }
            System.out.println();
        }
    }
}
    
    

