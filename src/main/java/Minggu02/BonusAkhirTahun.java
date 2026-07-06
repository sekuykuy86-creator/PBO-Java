package Minggu02;

import java.util.Scanner;

public class BonusAkhirTahun {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int gol, masakerja, umur;
        long bonus = 0;
        
        System.out.println("===Program Bonus Akhir Tahun===");
        System.out.println("Golongan Karyawan : \n 1. Staf\n 2. Non-status");
        System.out.println("=============================");
        System.out.print("Golongan anda (1/2)\t: ");
        gol = in.nextInt();
        System.out.print("Lama kerja\t\t: ");
        masakerja = in.nextInt();
        System.out.print("Usia \t\t\t: ");
        umur = in.nextInt();

        switch(gol) {
            case 1:
                if (masakerja >= 5 && umur >= 45) {
                    bonus = 10000000;
                } else if (masakerja >= 5 && umur < 45) {
                    bonus = 7000000;
                } else { 
                    bonus = 5000000;
                }
                break;
                
            case 2:
                if (masakerja > 5 && umur > 45) {
                    bonus = 6000000;
                } else { 
                    bonus = 2500000;
                }
                break; 
                
            default: 
                System.out.println("Golongan anda Salah");
                bonus = 0;
                break;
        }

        System.out.println("Bonus akhir tahun anda\t: Rp." + bonus + ",-");
    }
}