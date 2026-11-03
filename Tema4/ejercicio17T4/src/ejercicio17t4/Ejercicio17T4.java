/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio17t4;

import java.util.Scanner;

/**
 *
 * @author Alicia
 */
public class Ejercicio17T4 {

    public static char pedirLetra(){
        Scanner entrada = new Scanner (System.in); //Generamos el escáner
        System.out.println("Intenta adivinarla, tiene que ser minuscula: ");
        char letra=entrada.nextLine().charAt(0); //Pedimos al usuario que introduzca una letra
        return letra;
    }
    
    public static char letraAleat(){
        int ascii=(int)(Math.random()*26)+97; //Generamos el nº aleatorio (ascii) correspondiente a las letras entre la a-z 
        return (char) ascii; //Pasamos el aleatorio a letra con el casting
    }
    
    public static void darPista(char letraAleat, char letraUser){
        if(letraUser<letraAleat){ //Generamos la estructura condicional, donde le indicará si la letra introducida es mayor o menor que la aleatoria
            System.out.println("Mi letra esta despues de la tuya.");
        }
        else if(letraUser>letraAleat){
            System.out.println("Mi letra esta antes que la tuya.");
    }
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        char letraAleat=letraAleat(); //Generamos las variables, en ésta recogemos el valor del método correspondiente
        char letraUser;
        int intentos=0;
        
        System.out.println("Juguemos a adivinar una letra de la -a- a la -z-");
        do{ //Hacemos el bucle
            letraUser=pedirLetra(); //Pedimos la letra y guardamos el resultado en la variable
            intentos++; //Sumamos un intento
            darPista(letraAleat, letraUser); //Pedimos la pista
        }while(letraUser!=letraAleat); //Se repetirá mientras ambas variables no sean iguales, es decir, se repetirá hasta que acierte
        System.out.println("Enhorabuena, lo has intentado " + intentos + " veces.");
    }
    
}
