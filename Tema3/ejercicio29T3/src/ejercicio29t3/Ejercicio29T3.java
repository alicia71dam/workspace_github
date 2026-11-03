/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio29t3;

import java.util.Scanner;

/**
 *
 * @author Alicia
 */
public class Ejercicio29T3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner (System.in); //Generamos el escáner
        
        double aleatorio = (Math.random()*100)+1; //Declaramos la variable aleatoria con el método de truncar
        int numPc=(int) aleatorio, numUser, numInt=0; //Declaramos las demás variables y hacemos el cast al aleatorio para que sea un entero
        
        System.out.println("Intenta adivinar el numero que he pensado del 1 al 100: ");
        do{ //Iniciamos el bucle
            System.out.println("Introduce tu numero: ");
            numUser=entrada.nextInt(); //Le pedimos al usuario que introduzca un número
            numInt++; //Se suma un intento
            
            if(numUser<numPc){ //Hacemos la condicional, si nuestro número es menor que el suyo, nos lo dirá
                System.out.println("¡Incorrecto! Mi numero es mayor.");
            }else if(numUser>numPc){ //En caso de que sea mayor que el suyo, nos lo dirá
                System.out.println("¡Incorrecto! Mi numero es menor.");
            }else{ //Y en otro caso, significará que hemos acertado
                System.out.println("¡Muy bien, has acertado!");
                System.out.println("Intentos:" + numInt);
            }
        }while(numUser!=numPc); //El bucle durará mientras el número introducido por el user sea diferente al número que ha generado el PC
        
    }
    
}
