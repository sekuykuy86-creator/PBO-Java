/*
NAMA    : Ferdy Aditama Putra
NIM     : 2501082021
KELAS   : TK-1A
 */
package PersegiPanjangEnkapsulasi;

public class PersegiPanjangEnkapsulasi {
    private int panjang;
    private int lebar;
    private static int jumlahObjek=0;
    
    public PersegiPanjangEnkapsulasi(){
            jumlahObjek++;
    }
    
    public PersegiPanjangEnkapsulasi(int panjangBaru, int lebarbaru){
            panjang=panjangBaru;
            lebar=lebarbaru;
            jumlahObjek++;
    }
    
    public void setPanjang(int panjangBaru){
        panjang=panjangBaru;
    }
    
    public int getPanjang(){
        return panjang;
    }
    
    public void setLebar(int lebar){
        this.lebar=lebar;
    }
    
    public int getLebar(){
        return lebar;
    }
    
    public static int getJumlahObjek(){
        return jumlahObjek;
    }
    
    public int getLuas(){
        return (panjang*lebar);
    }
    
    public int getKeliling(){
        return (2*(panjang+lebar));
    }
}
