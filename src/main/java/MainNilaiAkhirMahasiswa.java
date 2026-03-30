/*
Nama    : Ferdy Aditama Putra
NIM     : 2501082021
Kelas   : TK1A
 */
import java.util.Scanner;

public class MainNilaiAkhirMahasiswa{
    public static void main(String[]args){
        NilaiAkhirMahasiswa mhs1=new NilaiAkhirMahasiswa();
        mhs1.nama="Ferdy Aditama Putra";
        mhs1.nim="2501082021";
        mhs1.tugas= 80;
        mhs1.uts=75;
        mhs1.uas=85;

        System.out.println("Semester 1");
        System.out.println("NIM         : " + mhs1.nim);
        System.out.println("Nama        : " + mhs1.nama);
        System.out.println("Nilai Akhir : " + mhs1.hitungNilaiAkhir());

        //
        NilaiAkhirMahasiswa mhs2=new NilaiAkhirMahasiswa("Ferdy Aditama Putra","2501082021",90,80,88);
        double na=mhs2.hitungNilaiAkhir();

        System.out.println("\nSemester 2");
        System.out.println("NIM         : "+mhs2.nim);
        System.out.println("Nama        : "+mhs2.nama);
        System.out.println("Nilai Akhir : "+na);

        //
        Scanner in=new Scanner(System.in);
        System.out.println("\nSemester 3");
        System.out.print("Masukkan Nama: ");
        String namaBaru=in.nextLine();
        System.out.print("Masukkan NIM: ");
        String nimBaru=in.nextLine();
        System.out.print("Nilai Tugas: ");
        double t=in.nextDouble();
        System.out.print("Nilai UTS: ");
        double u=in.nextDouble();
        System.out.print("Nilai UAS: ");
        double a=in.nextDouble();

        NilaiAkhirMahasiswa mhs3=new NilaiAkhirMahasiswa(namaBaru,nimBaru,t,u,a);
        System.out.println("NIM         : "+mhs3.nim);
        System.out.println("Nama        : "+mhs3.nama);
        System.out.println("Nilai Akhir : "+mhs3.hitungNilaiAkhir());
    }
}