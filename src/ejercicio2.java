
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Xxped
 */
public class ejercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       
 Scanner lector=new Scanner(System.in);
        int num,edad;
         char nombre;
         double valor;
         
                System.out.println("Por favor ingrese un numero");
                num=lector.nextInt();
                
                if (num==1){
                    System.out.println("ingrese un nombre:");
                    nombre=lector.next() .charAt(0);
                    System.out.println("Ingrese una edad");
                edad=lector.nextInt();
                    System.out.println("El nombre ingresado es: "+nombre);
                    System.out.println("La edad ingresada es: "+edad);
                    
                }else if (num==2){
                    System.out.println("Ingrese el precio de un produvto:");
                    valor=lector.nextDouble();
                    System.out.println("tiene un descuento del 30% el cual es:"+(valor-(valor*0.30)));
      
                }
    }
}

    
