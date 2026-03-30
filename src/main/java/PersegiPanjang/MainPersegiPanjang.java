/*
Nama    : Ferdy Aditama Putra
NIM     : 2501082021
Kelas   : TK1A
 */
import java.util.Scanner;

public class MainPersegiPanjang{
    public static void main(String[]args){
        PersegiPanjang pp1=new PersegiPanjang();
        pp1.panjang=20;
        pp1.lebar=10;
        
        int luas=pp1.hitungLuas();
        System.out.println("Objek Persegi Panjang Pertama");
        System.out.println("panjang = "+pp1.panjang);
        System.out.println("Lebar   = "+pp1.lebar);
        System.out.println("Luas    = "+luas);
        System.out.println("Keliling= "+pp1.hitungKeliling());
        
        //
        PersegiPanjang pp2=new PersegiPanjang(10,5);
        luas=pp2.hitungLuas();
        
        System.out.println("\nObjek Persegi Panjang Kedua");
        System.out.println("panjang = "+pp2.panjang);
        System.out.println("Lebar   = "+pp2.lebar);
        System.out.println("Luas    = "+luas);
        System.out.println("Keliling= "+pp2.hitungKeliling());
        
        //
        Scanner in=new Scanner(System.in);
        System.out.println("\nObjek Persegi Panjang Ketiga");
        System.out.print("panjang   = ");
        int p=in.nextInt();
        System.out.print("lebar = ");
        int l=in.nextInt();
        
        PersegiPanjang pp3=new PersegiPanjang(p,l);
        System.out.println("Luas    = "+pp3.hitungLuas());
        System.out.println("Keliling= "+pp3.hitungKeliling());
    }
}