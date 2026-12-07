/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio15t5;

/**
 *
 * @author Alicia
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Creamos los objetos parametrizados
        Direccion direccion1=new Direccion("Calle de Alcalá", 14, 3, "Madrid");
        Direccion direccion2=new Direccion("Calle de Balmes", 78, 2, "Barcelona");
        Direccion direccion3=new Direccion("Calle Sierpes", 25, 1, "Sevilla");
        
        Empleado empleado1=new Empleado("Elena", 1500, direccion1);
        Empleado empleado2=new Empleado("Cristina", 2100, direccion2);
        Empleado empleado3=new Empleado("Juan", 1900, direccion3);
        
        //Los mostramos
        System.out.println("Empleado 1: \n" + empleado1.toString());
        System.out.println("Empleado 2: \n"  + empleado2.toString());
        System.out.println("Empleado 3: \n" + empleado3.toString());
    }
}
