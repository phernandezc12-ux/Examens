
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Xxped
 */
public class ejercico3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector=new Scanner (System.in);
        
        float costo, descuento, total;
        
        System.out.println("Ingrese el costo del medicamento: ");
        costo=lector.nextFloat();
        descuento=(float) (costo*0.10);
        total=costo-descuento;
        System.out.println("El costo es: "+costo);
        System.out.println("El descuento es: "+descuento);
        System.out.println("El total es:"+total);
    }

    }
    

