/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio27t3;

import java.util.Scanner;

/**
 *
 * @author Alicia
 */
public class Ejercicio27T3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in); //Generamos el escáner
        int num1, num2, result, operacion=0; //Declaramos las variables
        
        System.out.println("Introduzca el primer numero: ");
        num1=entrada.nextInt(); //Pedimos al usuario que introduzca un número
        System.out.println("Introduzca el segundo numero: ");
        num2=entrada.nextInt(); //Pedimos que nos introduzca otro
        

        
        do{ //Iniciamos el bucle y le damos opciones a elegir
            System.out.println("Elige el numero 1 para sumar ambos numeros: ");
            System.out.println("Elige el numero 2 para restar ambos numeros: ");
            System.out.println("Elige el numero 3 para multiplicar ambos numeros: ");
            System.out.println("Elige el numero 4 para dividir ambos numeros: ");
            System.out.println("Elige el numero 5 para salir: ");
            operacion=entrada.nextInt(); //Pedimos al usuario que elija una opción con un número
                switch(operacion){ //Creamos la estructura condicional, haciendo la operación pertinente en cada case o saliendo del programa
                    case 1: {
                        result=num1+num2;
                        System.out.println("El resultado de la suma es: " + result);
                        break;
                    }
                    case 2: {
                        result=num1-num2;
                        System.out.println("El resultado de la resta es: " + result);
                        break;
                    }
                    case 3: {
                        result=num1*num2;
                        System.out.println("El resultado de la multiplicacion es: " + result);
                        break;
                    }
                    case 4: {
                        try{ //Capturamos el error que puede dar el divisor 0
                            result=num1/num2;
                        }
                        catch(ArithmeticException e){
                            System.out.println("Error: " + e.getMessage());
                            result=0;
                        }
                        System.out.println("El resultado de la division es: " + result);
                        break;
                    }
                    case 5: {
                        System.out.println("¡Adios!");
                        break;
                    }
                    default: { //En caso de que haya elegido un número diferente a los indicados, se le indicará
                        System.out.println("Opcion no valida.");
                        break;
                    }
            }
        
        }while(operacion!=5); //El bucle durará mientras elija algo diferente a 5
    }
}
