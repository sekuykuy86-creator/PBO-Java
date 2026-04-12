/*
NAMA    : Ferdy Aditama Putra
NIM     : 2501082021
KELAS   : TK-1A
 */
package PersegiPanjangEnkapsulasi;

import java.util.Scanner;

public class MainPersegiPanjangEnkapsulasi {
    public static void main(String[] args) {
        PersegiPanjangEnkapsulasi pp1= new PersegiPanjangEnkapsulasi();
        pp1.setPanjang(20);
        pp1.setLebar(10);
        int luas=pp1.getLuas();
        System.out.println("Objek Persegi Panjang pertama");
        System.out.println("Panjang     = "+pp1.getPanjang());
        System.out.println("Lebar       = "+pp1.getLebar());
        System.out.println("Luas        = "+luas);
        System.out.println("Keliling    = "+pp1.getKeliling());
        
        PersegiPanjangEnkapsulasi pp2= new PersegiPanjangEnkapsulasi(10,5);
        luas=pp2.getLuas();
        System.out.println("\nObjek Persegi Panjang pertama");
        System.out.println("Panjang     = "+pp2.getPanjang());
        System.out.println("Lebar       = "+pp2.getLebar());
        System.out.println("Luas        = "+luas);
        System.out.println("Keliling    = "+pp2.getKeliling());
        
        Scanner in=new Scanner(System.in);
        System.out.println("\nObjek Persegi Panjang Ketiga");
        System.out.print("Panjang: ");
        int panjang=in.nextInt();
        System.out.print("Lebar: ");
        int lebar=in.nextInt();
        PersegiPanjangEnkapsulasi pp3=new PersegiPanjangEnkapsulasi(panjang,lebar);
        System.out.println("Luas= "+pp3.getLuas());
        System.out.println("Keliling= "+pp3.getKeliling());
    }
    
}

