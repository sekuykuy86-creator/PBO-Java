/*
NAMA    : Ferdy Aditama Putra
NIM     : 2501082021
KELAS   : TK-1A
 */
package MahasiswaEnkapsulasi;

public class MahasiswaEnkapsulasi {
    private String nama;
    private String nim;
    private String jurusan;
    private int umur;
    private double ipk;
    
    public MahasiswaEnkapsulasi(){
        
    }
    
    public MahasiswaEnkapsulasi(String nama,String nim){
        this.nama=nama;
        this.nim=nim;
    }
    
    public MahasiswaEnkapsulasi(String nama,String nim,String jurusan,int umur,double ipk){
        this.nama=nama;
        this.nim=nim;
        this.jurusan=jurusan;
        this.umur=umur;
        this.ipk=ipk;
    }
    
    public String getNama(){
        return nama;
    }
    
    public String getNim(){
        return nim;
    }
    
    public String getJurusan(){
        return jurusan;
    }
    
    public int getUmur(){
        return umur;
    }
    
    public double getIpk(){
        return ipk;
    }
    
    public void setNama(String nama){
        this.nama=nama;
    }
    
    public void setNim(String nim){
        this.nim=nim;
    }
    
    public void setJurusan(String jurusan){
        this.jurusan=jurusan;
    }
    
    public void setUmur(int umur){
        this.umur=umur;
    }
    
    public void setIpk(double ipk){
        this.ipk=ipk;
    }
    
    public void tampilInfo(){
        System.out.println("-----Data Mahasiswa-----");
        System.out.println("Nama    : "+this.nama);
        System.out.println("NIM     : "+this.nim);
        System.out.println("Jurusan : "+this.jurusan);
        System.out.println("Umur    : "+this.umur);
        System.out.println("IPK     : "+this.ipk);
    }
    
    public String kelulusan(){   
        if(this.ipk>=3.0){
            return "Lulus";
        }else{
            return "tidak Lulus";
        }
    }
}
