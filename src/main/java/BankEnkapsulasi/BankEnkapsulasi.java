/*
NAMA    : Ferdy Aditama Putra
NIM     : 2501082021
KELAS   : TK-1A
 */
package BankEnkapsulasi;

public class BankEnkapsulasi {
    private String nama;
    private String noRek;
    private double saldo;
    
    public BankEnkapsulasi(){
        
    }
    
    public BankEnkapsulasi(String nasabah,String noRek){
        nama=nasabah;
        this.noRek=noRek;
    }
    
    public BankEnkapsulasi(String nama,String norek,double saldo){
        this.nama=nama;
        noRek=norek;
        this.saldo=saldo;
    }
    
    public String getNama(){
        return nama;
    }
    
    public String getNoRek(){
        return noRek;
    }
    
    public double getSaldo(){
        return saldo;
    }
    
    public void setNama(String nama){
        this.nama=nama;
    }
    
    public void setNoRek(String noRek){
        this.noRek=noRek;
    }
    
    public void setSaldo(int saldo){
        this.saldo=saldo;
    }
    
    public void tampilInfo(){
        System.out.println("-----DATA REKENING-----");
        System.out.println("Nama        : "+this.nama);
        System.out.println("No.Rekening : "+this.noRek);
        System.out.println("Saldo       : "+this.saldo);
    }
    
    public void deposito(double uang){
        if (uang > 0) {
            saldo += uang;
            System.out.println("Deposit sukses: " + uang);
        } 
        else {
            System.out.println("ERROR!");
        }
    }
    
    public void withdraw(double uang) {
        if (uang <= saldo) {
            saldo -= uang;
            System.out.println("Withdraw sukses: " + uang);
        } 
        else {
            System.out.println("Saldo tidak cukup!");
        }
    }
}
