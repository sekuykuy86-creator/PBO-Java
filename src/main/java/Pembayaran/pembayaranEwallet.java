/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pembayaran;

/**
 *
 * @author LAB_P1_PC02
 */
public class pembayaranEwallet extends pembayaran{
    private String namaEwallet;

    public pembayaranEwallet(String namaEwallet, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.namaEwallet = namaEwallet;
    }

    public String getNamaEwallet() {
        return namaEwallet;
    }

    public void setNamaEwallet(String namaEwallet) {
        this.namaEwallet = namaEwallet;
    }
    
    @Override
    public void prosesPembayaran(){
        System.out.println("Pembayaran melalui E-wallet: ");
        System.out.println("E-wallet: " + namaEwallet);
        System.out.println("ID Transaksi: "+idTransaksi);
        System.out.println("Jumlah bayar: "+jumlahBayar);
    }
}
