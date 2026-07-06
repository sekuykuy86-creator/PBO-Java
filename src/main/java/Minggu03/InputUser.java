/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Minggu03;

/**
 *
 * @author LAB-SI-PC
 */
import java.util.Scanner;
public class InputUser {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner in = new Scanner(System.in);
    int angka,banyak;
    System.out.print("masukkan angka = ");
    angka = in.nextInt();
    banyak = 1;
    while(angka>0)
    {
        System.out.print("\t"+banyak);
        banyak++;
    }
    System.out.println("Hasil = "+banyak);
    }
    
}