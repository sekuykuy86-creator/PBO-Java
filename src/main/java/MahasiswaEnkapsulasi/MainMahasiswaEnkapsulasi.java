/*
NAMA    : Ferdy Aditama Putra
NIM     : 2501082021
KELAS   : TK-1A
 */
package MahasiswaEnkapsulasi;

import java.util.Scanner;

public class MainMahasiswaEnkapsulasi {
    public static void main(String[]args){
        MahasiswaEnkapsulasi mhs1=new MahasiswaEnkapsulasi();
        mhs1.setNama("Ferdy Aditama Putra");
        mhs1.setNim("2501082021");
        mhs1.setJurusan("Teknologi informasi");
        mhs1.setUmur(18);
        mhs1.setIpk(3.63);

        System.out.println("Semester 1");
        System.out.println("Nama        : " + mhs1.getNama());
        System.out.println("NIM         : " + mhs1.getNim());
        System.out.println("Jurusan     : " + mhs1.getJurusan());
        System.out.println("Umur        : " + mhs1.getUmur());
        System.out.println("IPK         : " + mhs1.getIpk());

        //
        MahasiswaEnkapsulasi mhs2=new MahasiswaEnkapsulasi("Ferdy Aditama Putra","2501082021","Teknologi Informasi",19,3.8);
        System.out.println("\nSemester 2");
        System.out.println("Nama        : "+mhs2.getNama());
        System.out.println("NIM         : "+mhs2.getNim());
        System.out.println("Jurusan     : "+mhs2.getJurusan());
        System.out.println("Umur        : "+mhs2.getUmur());
        System.out.println("IPK         : "+mhs2.getIpk());

        //
        Scanner in=new Scanner(System.in);
        System.out.println("\nSemester 3");
        System.out.print("Masukkan Nama : ");
        String nama=in.nextLine();
        System.out.print("Masukkan NIM  : ");
        String nim=in.nextLine();
        System.out.print("Masukkan Jurusan: ");
        String jurusan=in.nextLine();
        System.out.print("Masukkan Umur : ");
        int umur=in.nextInt();
        System.out.print("Masukkan IPK  : ");
        double ipk=in.nextDouble();

        MahasiswaEnkapsulasi mhs3=new MahasiswaEnkapsulasi(nama,nim,jurusan,umur,ipk);
        System.out.println("Nama        : "+mhs3.getNama());
        System.out.println("NIM         : "+mhs3.getNim());
        System.out.println("Jurusan     : "+mhs3.getJurusan());
        System.out.println("Umur        : "+mhs3.getUmur());
        System.out.println("IPK         : "+mhs3.getIpk());
    }
}
