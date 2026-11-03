/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio20t4;

import java.util.Scanner;

/**
 *
 * @author Alicia
 */
public class Ejercicio20T4 {

    public static final String RESPUESTA1="Madrid"; //Declaramos las constantes
    public static final String RESPUESTA2="Colon";
    
    public static int pregunta1(){
        Scanner entrada=new Scanner(System.in); //Generamos el escáner
        String respuesta; //Declaramos las variables
        int nota=0;
        System.out.println("1a pregunta: ¿Cuál es la capital de España?: ");
        respuesta=entrada.nextLine(); //Pedimos la respuesta al usuario
        if(respuesta.equalsIgnoreCase(RESPUESTA1)){ //Hacemos la condicional donde si acierta se le sumará 5 puntos a la nota
            System.out.println("Muy bien, respuesta correcta.");
            nota+=5;
        }
        else{ //Y si no, no se le sumará nada y se le indicará cuál es la respuesta correcta
            System.out.println("No es correcto. La respuesta es " + RESPUESTA1);
        }
        return nota; //Devolvemos el valor de la nota
    }
    
    public static int pregunta2(){
        Scanner entrada=new Scanner(System.in); //Generamos el escáner
        String respuesta; //Declaramos las variables
        int nota=pregunta1(); //Recogemos la nota que haya sacado en la primera pregunta
        System.out.println("2a pregunta: ¿Quién descubrió América?: ");
        respuesta=entrada.nextLine(); //Le pedimos una respuesta al usuario
        if(respuesta.equalsIgnoreCase(RESPUESTA2)){ //Hacemos la estructura condicional donde si acierta se le añaden 5 puntos a la nota
            System.out.println("Muy bien, respuesta correcta.");
            nota+=5;
        }
        else{ //Y si no, como antes, no suma nada y se le indica la respuesta correcta
            System.out.println("No es correcto. La respuesta es " + RESPUESTA2);
        }
        return nota; //Devolvemos el valor de la nota
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Examen de cultura general");
        System.out.println("Por favor, responde sin tildes"); //Pedimos que no responda con tilde, ya que el programa no las reconocería tal y como están declaradas
        int nota=pregunta2(); //Recogemos el valor de la nota final
        System.out.println("Nota del examen:" + nota);
    }
    
}
