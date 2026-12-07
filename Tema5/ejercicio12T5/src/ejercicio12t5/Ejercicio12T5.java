/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio12t5;

import java.util.Scanner;

/**
 *
 * @author Alicia
 */
public class Ejercicio12T5 {

    //Creamos los métodos para pedirle al usuario los datos
    public static float pedirCateto1(){
        Scanner entrada= new Scanner(System.in);
        System.out.println("Introduce la longitud del primer cateto: ");
        return entrada.nextFloat();
    }
    
    public static float pedirCateto2(){
        Scanner entrada= new Scanner(System.in);
        System.out.println("Introduce la longitud del segundo cateto: ");
        return entrada.nextFloat();
    }
    
    //Método para calcular la hipotenusa
    public static float calcularHipotenusa(Triangulo t){
        float hipotenusa=(float)Math.hypot(t.getCateto1(),t.getCateto2());
        return hipotenusa;
    }
    
    //Método para mostrar el resultado
    public static void mostrarResultado(Triangulo t){
        System.out.println("La hipotenusa de este triángulo mide " + calcularHipotenusa(t));
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Triangulo triangulo=new Triangulo(pedirCateto1(), pedirCateto2()); //Creamos el objeto de forma parametrizada
        
        mostrarResultado(triangulo); //Mostramos
        
    }
    
}
