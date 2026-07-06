/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Kuis_13042026;

/**
 *
 * @author HYPE AMD
 */
public class MainKue {
    public static void main(String[] args) {
        Kue kue1 = new Kue("Bolu Kukus Pandan", 35000, 10, "Kue Basah");
        Kue kue2 = new Kue("Nastar Nanas", 75000, 5, "Kue Kering");
        kue1.tampilkanInfo();
        kue2.tampilkanInfo();
    }
}