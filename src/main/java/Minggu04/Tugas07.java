//Nama : FerdyAditamaPutra
//Nim  : 2501082021

import java.util.Scanner;

public class Tugas07 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Jam lembur : ");
        int jam = in.nextInt();
        if (jam > 50) jam = 50; // Batas maksimal

        int upah;
        if (jam <= 20) {
            upah = jam * 2000;
        } else {
            upah = jam * 3000;
        }
        System.out.println("Total upah lembur: Rp " + upah);
    }
}