/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio14t4;

import java.util.Scanner;

/**
 *
 * @author Alicia
 */
public class Ejercicio14T4 {

    public static int pedirNum(){
        Scanner entrada = new Scanner (System.in); //Generamos el escáner
        int cant; //Declaramos la variable
        System.out.println("Introduzca un numero: ");
        cant=entrada.nextInt(); //Le pedimos un nº al usuario
        while(!comprobar(cant)){ //Realizamos el bucle para pedirle un nº mayor que 0
            System.out.println("Por favor, introduce un numero mayor que 0: ");
                cant=entrada.nextInt();
        }
        return cant;
    }
    
    public static boolean comprobar(int cant){
        boolean valido=false; //Declaramos la variable
        if(cant>0){ //Realizamos la estructura condicional para comprobar que el nº es mayor que 0
            valido=true;
        }
        return valido;
    }
    
    public static void calcular(int cant){
        int mult=0; //Declaramos la variable
        for(int i=1;i<=cant;i++){ //Hacemos el bucle que empiece por el 1 y llegue al nº introducido por el usuario
            if(i%3==0){ //Le pedimos que imprima el nº si el resto entre 3 es 0
                System.out.println(i);
                mult++; //En el caso, que sume 1 en la variable donde calculamos cuántos múltiplos hemos encontrado
            }
        }
        System.out.println("Total de numeros: " + mult);
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int cant=pedirNum(); //Recogemos el valor de la variable y en las dos siguientes líneas se la pasamos a otros métodos
        comprobar(cant);
        calcular(cant);      
    }
    
}
