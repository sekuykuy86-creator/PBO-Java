/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Minggu02;

import java.util.Scanner;
public class KelipatanLima {
    public static void main(String[] args)
    {
        int bilangan;
        
        Scanner in = new Scanner(System.in);
        
        System.out.println("===Program Menentukan Kelipatan 5 atau bukan");
        System.out.print("Bilangan = ");
        bilangan = in.nextInt();
        if (bilangan%5==0)
            System.out.println(bilangan +" merupakan bilangan kelipatan");
        else 
            System.out.println(bilangan +" Bukan bilangan kelipatan 5");
    }
    
}