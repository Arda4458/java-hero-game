/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ilkproje;

import java.util.Random;

/**
 *
 * @author Arda
 */
public class Hero {
    int altın;
    int can;
    int guc;
    String isim;
    public Hero(String isim){
        this.isim=isim;
    }
    
    public void avlan(){
        if(can<=0){
            System.out.println("Karakter olu islem yapilamaz...");
            return;
        }
        
            
        System.out.println(isim+" avlaniyor...");
        if(can<=0){
            System.out.println("Karakter olu islem yapilamaz...");
        }
        Random r = new Random();
    int rd = r.nextInt(0,100);
    int c = r.nextInt(0,60);
        altın+=rd;
        can-=c;
        System.out.println("Giden can: "+c);
        System.out.println("Kazanilan altin: "+rd+" Mevcut altin: "+altın);
        if(can<=0){
        System.out.println("Mevcut can: 0 ");
        }
        else 
            System.out.println("Mevcut can: "+can);
}

        public void bilgiGoster(){
            if(can>0){
                
            
            System.out.println(isim+": Can:"+can+" Altin:"+altın+" Guc:"+guc);
            }
            else
          System.out.println(isim+": Can:0"+" Para:"+altın+" Guc:"+guc);
        }
        public void dinlen(){
            if(can<=0){
                System.out.println("Karakter olu islem yapilamaz...");
            }
        if(can>0){
            System.out.println("Dinleniliyor...");
            Random d = new Random();
            int x = d.nextInt(0,20);
            can+=x;
            System.out.println("Kazanilan can: "+x);
            System.out.println("Mevcut can: "+can);
            }
        }
        public void iksirİc(){
            if(can<=0){
                System.out.println("Karakter olu islem yapilamaz...");
            }
            if(can>0){
                if(altın<100){
                    System.out.println("Maalesef altininiz yetmiyor");
                    return;
                }
                System.out.println("Iksir 100 altina satin aliniyor...");
                altın-=100;
                System.out.println("Iksir iciliyor...");
                Random k = new Random();
                int f = k.nextInt(25,50);
                can+=f;
                if(can>100){
                    can=100; }
                System.out.println("Kazanilan can: "+f);
                System.out.println("Mevcut can: "+can);
                
            }}}