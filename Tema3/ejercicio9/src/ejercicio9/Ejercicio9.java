/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio9;

import java.util.Scanner;

/**
 *
 * @author Alicia
 */
public class Ejercicio9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in); //Generamos el escáner
        byte num1, num2, num3, num4, aux; //Declaramos las variables
        System.out.println("Por favor, introduzca el primer numero: "); 
        num1=entrada.nextByte(); //Le pedimos al usuario un número
        
        System.out.println("Ahora, introduzca un segundo numero: ");
        num2=entrada.nextByte(); //Le pedimos otro número
        
        System.out.println("Introduzca el tercer numero: ");
        num3=entrada.nextByte(); //Le pedimos un tercer número
        
        System.out.println("Por último, introduzca un cuarto numero: ");
        num4=entrada.nextByte(); //Y por último, un cuarto
        
        if(num1>num2){ //Vamos desplazando para que los números más grandes vayan quedando al final, esta vez al num4
            aux=num1;
            num1=num2;
            num2=aux;
        }
        if(num2>num3){
            aux=num2;
            num2=num3;
            num3=aux;
        }
        if(num3>num4){
            aux=num3;
            num3=num4;
            num4=aux;
        }
        if(num1>num2){ //Volvemos a hacerlo hasta llegar al num3, igual que antes
            aux=num1;
            num1=num2;
            num2=aux;
        }
        if(num2>num3){
            aux=num2;
            num2=num3;
            num3=aux;
        }
        if(num1>num2){ //Ahora lo hacemos para que llegue al num2 y terminar de ordenar
            aux=num1;
            num1=num2;
            num2=aux;
        }
        System.out.println("El orden de los números introducidos es el " + num1 + " - " + num2 + " - " + num3 + " - " + num4);
    }
    
}
