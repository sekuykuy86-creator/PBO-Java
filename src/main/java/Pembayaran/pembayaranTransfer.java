/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pembayaran;

/**
 *
 * @author LAB_P1_PC02
 */
public class pembayaranTransfer extends pembayaran{
    public String namaBank;

    public pembayaranTransfer(String namaBank, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.namaBank = namaBank;
    }

    public String getNamaBank() {
        return namaBank;
    }

    public void setNamaBank(String namaBank) {
        this.namaBank = namaBank;
    }

    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran melalui transfer: ");
        System.out.println("Nama bank: " + namaBank);
        System.out.println("ID Transaksi: "+idTransaksi);
        System.out.println("Jumlah bayar: "+jumlahBayar);
    }
    
}
