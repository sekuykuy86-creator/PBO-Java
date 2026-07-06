/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minggu02;

import java.util.Scanner; 
public class GajiPegawai {
    public static void main(String[] args)
    {
        int upahreguler = 50000;
        int upahlembur = 70000;
        int jamkerjareguler, jamkerjalembur, gajisebulan;
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("===Program Mengitung Gaji Bulanan Pegawai===");
        System.out.print("\tJam Kerja reguler\t=");
        jamkerjareguler = input.nextInt(); 
        System.out.print("\tJam Kerja lembur\t=");
        jamkerjalembur = input.nextInt();
        gajisebulan = (jamkerjareguler*upahreguler)+(jamkerjalembur*upahlembur);
        System.out.println("\tGaji Pegawai bulan ini\t= "+gajisebulan); 
    }
}