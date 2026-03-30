/*
Nama    : Ferdy Aditama Putra
NIM     : 2501082021
Kelas   : TK1A
 */
public class PersegiPanjang {
    int panjang, lebar;
    
    PersegiPanjang(){
        
    }
    
    PersegiPanjang(int a, int b){
        panjang=a;
        lebar=b;
    }
    
    int hitungLuas(){
        return (panjang*lebar);
    }
    
    int hitungKeliling(){
        return (2*(panjang*lebar));
    }
}
