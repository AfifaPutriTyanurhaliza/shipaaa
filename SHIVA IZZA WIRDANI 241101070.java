/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package kalkulator.sederhana;

/**
 *
 * @author User-29
 */
public class KalkulatorSederhana {

    /**
     * @param args the command line arguments
     */
       public static void main(String[] args) {
        penjumlahan jumlah = new penjumlahan(  10, 10,"hasil");
        pengurangan kurang = new pengurangan( 20, 20,"hasil");
        perkalian kali = new perkalian(30,30,"hasil");
        pembagian bagi = new pembagian(40,5,"hasil");
        kuadrat kuadrat = new kuadrat (2,"hasil");
        akar akar = new akar (100);
                      }
       
       private static class penjumlahan {
           
           public penjumlahan (int a,int b,String keterangan) {
  System.out.println(keterangan);
           
           int c;
           c = a+b;
           System.out.println(c); 
           }
       }
       
               // TODO code application logic here
        private static class pengurangan {
           
           public pengurangan(int a,int b, String keterangan) {
  System.out.println(keterangan);
           
           int c;
           c = a-b;
           System.out.println(c);     
        
    }
       }

 private static class perkalian {
           
           public perkalian (int a, int b, String keterangan) {
  System.out.println(keterangan);
           
           int c;
           c = a*b;
           System.out.println(c);  
           }
 }
  private static class pembagian {
           
           public pembagian (int a, int b, String keterangan) {
  System.out.println(keterangan);
           
           int c;
           c = a/b;
           System.out.println(c);
           }
  }  
 private static class kuadrat {
           
           public kuadrat (int a, String keterangan) {
  System.out.println(keterangan);
           
           int c;
           c = a*a;
           System.out.println(c);   
           }
 }
 private static class akar {
           
           public akar (int a) {
  System.out.println("hasil");
           
          double hasil = Math.sqrt (a);
           System.out.println(hasil); 
           }
 }
}