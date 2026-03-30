/*
Nama    : Ferdy Aditama Putra
NIM     : 2501082021
Kelas   : TK1A
 */
public class NilaiAkhirMahasiswa{
    String nama,nim;
    double tugas,uts,uas;

    NilaiAkhirMahasiswa(){
    }

    NilaiAkhirMahasiswa(String n,String m,double tgs,double ut,double ua){
        nama=n;
        nim=m;
        tugas=tgs;
        uts=ut;
        uas=ua;
    }

    double hitungNilaiAkhir(){
        return (0.25*tugas)+(0.35*uts)+(0.40*uas);
    }
}