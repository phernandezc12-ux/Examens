/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenclase;

import java.util.Scanner;

/**
 *
 * @author Xxped
 */
public class Examenclase {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
      double nota, promedio=0;
        int i=1;
        Scanner lector=new Scanner(System.in);
        System.out.println("ingrese 10 notas ");
        do{
           nota=lector.nextDouble();
           promedio = promedio + nota;
        i=i+1;
        }while(i<=10);
        nota=promedio/i;
        if(nota>7){
            System.out.println("Promocionado");
        }else if (nota>=4 & nota<=7){
            System.out.println("Regular");
        }else if(nota>=1 & nota<4){
            System.out.println("Reprobado");
        }else{
            System.out.println("ingrese valores validos");
        }
    }
}