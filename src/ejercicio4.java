
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Xxped
 */
public class ejercicio4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        int empleado,sueldo,cont1=0,cont2=0,cont3=0,tot=0; 
        System.out.println("Ingrese la cantidad de empleados: ");
        empleado=sc.nextInt();
        
        for(int i=0;i<empleado;i++){
            System.out.println("Ingrese el primer sueldo");
            sueldo=sc.nextInt();
            if(sueldo>=100 && sueldo<=500){
            tot=tot+sueldo;
            if(sueldo==100){
                cont1++;
            }else if(sueldo==300){
                cont2++;
            }else if(sueldo>300){
                cont3++;
            }
            }else{
                System.err.println("El sueldo exede la cantidad");
                break;
            }
        }
        System.out.println("Existen " + cont1 + "Numero de empleados que cobran Q.100.00");
        System.out.println("Existen " + cont2 + "Numero de empleados que cobran Q.300.00");
        System.out.println("Existen " + cont3 + "Numero de empleados que cobran mas de Q.300.00");
        System.out.println("Los gastos en sueldos de la emprese son de Q."+tot);
    }
    }
    

