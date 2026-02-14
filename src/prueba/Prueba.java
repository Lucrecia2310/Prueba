/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prueba;

import java.util.Scanner;

/**
 *
 * @author lucrecia
 */
public class Prueba {
  private int num1 = 0;
     private int num2 = 0;
     private int resultado = 0;
     private int a = 0;
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        System.out.println("Hello word");
        switch (a) {
            case 1:
                   CalcularSuma();
            case 2:
                
        }
    }
   
     
    public static int CalcularSuma (){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese el primer digiton");
        int num1 = sc.nextInt();
          System.out.println("Ingrese el segudo digito");
        int num2 = sc.nextInt();
        
       int resultado = num1 + num2;
        System.out.println("El resultado de la suma es: " + resultado);
        return resultado;
       
}
}
