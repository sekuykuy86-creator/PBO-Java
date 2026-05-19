/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pembayaran;

/**
 *
 * @author LAB_P1_PC02
 */
public class pembayaranKredit extends pembayaran{
    private String nomorKartu;

    public pembayaranKredit(String nomorKartu, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.nomorKartu = nomorKartu;
    }

    public String getNomorKartu() {
        return nomorKartu;
    }

    public void setNomorKartu(String nomorKartu) {
        this.nomorKartu = nomorKartu;
    }
    

    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran melalui kartu kredit: ");
        System.out.println("Nomor Kartu: " + nomorKartu);
        System.out.println("ID Transaksi: "+idTransaksi);
        System.out.println("Jumlah bayar: "+jumlahBayar);
    }
    
}
