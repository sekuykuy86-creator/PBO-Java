/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Pembayaran;

import java.util.Scanner;

/**
 *
 * @author LAB_P1_PC02
 */
public class mainPembayaran {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        //Deklarsi variabel objek dengan inisialisai nilai awal null
        pembayaran bayar=null;
        
        System.out.println("---Sistem Pembayaran Toko Online---");
        System.out.println("Masukkan ID Transaksi= ");
        String id=scanner.nextLine();
        
        System.out.println("masukkan jumlah bayar= ");
        double jumlah=scanner.nextDouble();
        
        System.out.println("Pilih metode pembayaran: ");
        System.out.println("1. Transfer Bank");
        System.out.println("2. Kartu Kredit");
        System.out.println("3. E-wallet");
        System.out.println("Pilihan metode pembayaran anda (1/2/3): ");
        int pilihan=scanner.nextInt();
        scanner.nextLine(); //buffer clear
        
        switch(pilihan){
            case 1 -> {
                System.out.println("Metode Transfer Bank");
                System.out.print("masukkan nama bank tujuan: ");
                String bank=scanner.nextLine();
                bayar=new pembayaranTransfer(bank,jumlah,id);
            }
            
            case 2 -> {
                System.out.println("Metode Katu Kredit");
                System.out.print("masukkan nomor kartu kredit: ");
                String kartu=scanner.nextLine();
                bayar=new pembayaranTransfer(kartu,jumlah,id);
            }
                     
            case 3 -> {
                System.out.println("Metode E-wallet");
                System.out.print("masukkan nama e-wallet: ");
                String nama=scanner.nextLine();
                bayar=new pembayaranTransfer(nama,jumlah,id);
            }
        }
        System.out.println("\n==konfirmasi Bukti Pembayaran");
        bayar.prosesPembayaran();
    }
}
