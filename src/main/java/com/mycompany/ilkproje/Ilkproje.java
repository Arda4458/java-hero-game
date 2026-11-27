/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ilkproje;

import java.util.Scanner;

public class Ilkproje {

    public static void main(String[] args) {
        
    Hero hr = new Hero("Arda");
    hr.altın = 100;
    hr.can =100;
    hr.guc = 100;
    
    
        Scanner sc = new Scanner(System.in);
        System.out.println("Karakter isminizi giriniz");
        hr.isim=sc.nextLine();
       int secim =-1;
       while(secim!=0 ){
           System.out.println("-----MENU-----");
           System.out.println("1-Avlan");
           System.out.println("2-Dinlen");
           System.out.println("3-Iksir ic(100 altin)");
           System.out.println("4-Bilgi Goster");
           System.out.println("5-Cikis");
           System.out.println("Seciminiz: ");
            secim = sc.nextInt();
           if(secim>5 || secim<1){
               System.out.println("Gecerli bir sayi giriniz");
           }
           if(secim==1){
               hr.avlan();
           }
           else if (secim==2){
               hr.dinlen();
           }
           else if(secim==3){
               hr.iksirİc();
           }
           else if(secim==4){
               hr.bilgiGoster();
           }
           if(secim==5){
               System.out.println("1-Yeniden dog");
               System.out.println("2-Cikis");
               int sec = sc.nextInt();
               if(sec==1){
                   System.out.println("Yeniden doguluyor...");
                   hr.altın =100;
                   hr.can=100;
                   hr.guc=100;
               }
               else if (sec==2){
                   System.out.println("Cikis yapiliyor...");
                   return;
               }
               else 
                   System.out.println("Gecerli sayi giriniz.");
       }
           
           
               
       }
    
    
}}

