/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio16t3;

/**
 *
 * @author Alicia
 */
public class Ejercicio16T3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int i, j=0; //Declaramos las variables
        System.out.println("Los números impares existentes entre el número 20 y el 160 son: ");
        
        for(i=20;i<=160;i++){ //El bucle será hasta que i sea igual o menor a 160, y va aumentando su valor en 1, empezando por 20
            if(i%2!=0){ //Pedimos que nos imprima el nº solo si el resto es distinto a 0
                System.out.print(i + " - ");
                j++; //La variable j cuenta los nº impares que hay, asique cuando la condición se cumple aumenta su valor en 1
            }
        }
        System.out.println("\nLa cantidad de números impares impresos han sido: " + j);
    }
    
}
