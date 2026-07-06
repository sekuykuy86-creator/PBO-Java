/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minggu05;

public class KelasMahasiswa {
    String NIM ;
    String Nama ;
    double tugas ;
    double uts ;
    double uas ;

    KelasMahasiswa(){
        
    }
    
    KelasMahasiswa(double a,double b, double c){
        tugas = a;
        uts = b;
        uas = c;   
    }

    double hitungNilaiAKhir(){
        return (tugas*0.25+uts*0.35+uas*0.40);
    }
    
}

    





   

   