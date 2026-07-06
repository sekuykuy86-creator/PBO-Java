//Nama : FerdyAditamaPutra
//Nim  : 2501082021

import java.util.Scanner;

public class Tugas04 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int bil;
        do {
            System.out.print("Masukkan bilangan genap: ");
            bil = in.nextInt();
        } while (bil % 2 != 0);
        System.out.println("Hasil: " + (bil + 1));
    }
}