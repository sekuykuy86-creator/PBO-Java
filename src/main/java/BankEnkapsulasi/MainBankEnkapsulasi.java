/*
NAMA    : Ferdy Aditama Putra
NIM     : 2501082021
KELAS   : TK-1A
 */
package BankEnkapsulasi;

import java.util.Scanner;

public class MainBankEnkapsulasi {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        System.out.println("=== INPUT DATA AKUN ===");
        System.out.print("Masukkan No Rekening : ");
        String noRek = in.nextLine();
        System.out.print("Masukkan Nama        : ");
        String nama = in.nextLine();
        System.out.print("Saldo                : ");
        double saldo = 1000000;

        BankEnkapsulasi be1 = new BankEnkapsulasi(noRek, nama, saldo);
        System.out.println("\n=== SALDO AWAL ===");
        be1.tampilInfo();
        System.out.print("\nMasukkan jumlah deposit : ");
        double deposito = in.nextDouble();
        be1.deposito(deposito);
        System.out.println("Saldo setelah deposit: " + be1.getSaldo());
        System.out.print("\nMasukkan jumlah withdraw : ");
        double withdraw = in.nextDouble();
        be1.withdraw(withdraw);
        System.out.println("Saldo setelah withdraw: " + be1.getSaldo());
    }
}