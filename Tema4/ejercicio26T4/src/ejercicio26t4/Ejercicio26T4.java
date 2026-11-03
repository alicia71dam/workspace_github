/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio26t4;

import java.util.Scanner;

/**
 *
 * @author Alicia
 */
public class Ejercicio26T4 {

    public static int pedirNum(){
        Scanner entrada= new Scanner(System.in); //Generamos el escáner
        int num; //Declaramos la variable
        System.out.println("Introduce un numero, por favor: ");
        num=entrada.nextInt(); //Le pedimos un nº al usuario
        return num; //Devolvemos el valor
    }
    
    public static boolean esPrimo(int num){
        int i; //Declaramos las variables
        boolean comprobar=true;
        if(num<=1){ //El nº será primo, a no ser que sea menor o igual a 1
            comprobar=false;
        }
        for(i=2;i<num;i++){ //Hacemos un bucle, donde el divisor empiece por 2 y vaya incrementando su valor hasta que sea un nº menor que el del usuario
            if(num%i==0){ //Si el resto es 0, no es primo
                comprobar=false;
            }
        }
       
        return comprobar;
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int num=pedirNum(); //Declaramos la variable y recogemos el valor del método
        esPrimo(num); //Le pasamos el valor de la variable al método correspondiente
        if(esPrimo(num)){ //Hacemos la estructura condicional para que compruebe si es primo o no y se lo imprima conforme lo haya comprobado el método
            System.out.println("El numero " + num + " es primo.");
        }
        else{
            System.out.println("El numero " + num + " no es primo.");
        }
    }
    
}
