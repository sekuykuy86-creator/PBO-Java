/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Minggu11;

/**
 *
 * @author acer
 */
public class PembayaranTunai extends Pembayaran implements CetakStruk{
    private double uang;

    public PembayaranTunai(double uang, double jumlahBayar, String idTransaksi) {
        super(jumlahBayar, idTransaksi);
        this.uang = uang;
    }

    public double getUang() {
        return uang;
    }

    public void setUang(double uang) {
        this.uang = uang;
    }

    public double getJumlahBayar() {
        return jumlahBayar;
    }

    public void setJumlahBayar(double jumlahBayar) {
        this.jumlahBayar = jumlahBayar;
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }
    
    
    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran tunai:");
        System.out.println("Jumlah Uang : Rp. "+uang);
        if(uang>=jumlahBayar){
            double kembalian = uang-jumlahBayar;
            System.out.println("Pembayaran Berhasil");
            System.out.println("Uang kembalian = Rp. "+kembalian);
        }else{
            double kekurangan = jumlahBayar-uang;
            System.out.println("Pembayaran Gagal,uang anfa kurang!!");
            System.out.println("kekurangan sebesar = Rp. "+kekurangan);
        }
    }

    @Override
    public void CetakStruk() {
        System.out.println("\n---Bukti PEMBAYAARAN TUNAI-----");
        System.out.println("ID Transaksi = "+idTransaksi );
        System.out.println("Total pembayaran = Rp "+jumlahBayar);
        System.out.println("Pembayaran dilakukan secara cash");
    }
    
}