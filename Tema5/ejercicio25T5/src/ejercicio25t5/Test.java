/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio25t5;

import java.util.Scanner;

/**
 *
 * @author Alicia
 */
public class Test {

        public static int pedirRam() { //Hacemos el método para pedirle al usuario la RAM
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce la cantidad de memoria RAM:");
        return entrada.nextInt();
    }

    public static int pedirDisco() { //Hacemos el método para pedirle al usuario el disco duro
        Scanner entrada = new Scanner(System.in);
        int disco;
        do {
            System.out.println("Introduce la capacidad del disco duro:");
            disco = entrada.nextInt();
            if (disco % 5 != 0) { //Si no es múltiplo de 5 se le volverá a pedir
                System.out.println("Debe ser múltiplo de 5.");
            }
        } while (disco % 5 != 0);
        return disco;
    }

    public static String pedirProcesador() { //Hacemos el método para pedirle el procesador
        Scanner entrada = new Scanner(System.in);
        String proc = "";
        int opcion;
        do {
            System.out.println("1.- AMD Ryzen 7 7800X3D");
            System.out.println("2.- Intel Core i7-14700K");
            System.out.println("3.- Intel Core i9-14900K");
            System.out.println("4.- AMD Ryzen 9 9950X");
            System.out.println("5.- AMD Ryzen 5 5600X");
            System.out.println("Elige el modelo de procesador:");
            opcion = entrada.nextInt();
            switch (opcion) { //Lo hacemos mediante una lista con opciones a elegir
                case 1:
                    proc = "AMD Ryzen 7 7800X3D";
                    break;
                case 2:
                    proc = "Intel Core i7-14700K";
                    break;
                case 3:
                    proc = "Intel Core i9-14900K";
                    break;
                case 4:
                    proc = "AMD Ryzen 9 9950X";
                    break;
                case 5:
                    proc = "AMD Ryzen 5 5600X";
                    break;
                default:
                    System.out.println("Elige una opción de la lista.");
            }
        } while (proc.equals(""));
        return proc;
    }

    public static String pedirGrafica() { //Hacemos el método para pedirle al usuario la gráfica
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el modelo de tarjeta gráfica:");
        return entrada.nextLine();
    }

    public static float pedirPrecio() { //Hacemos el método para pedirle al usuario el precio, que debe ser mayor que 0 y si no se le volverá a pedir
        Scanner entrada = new Scanner(System.in);
        float precio;
        do {
            System.out.println("Introduce el precio:");
            precio = entrada.nextFloat();
            if (precio <= 0) {
                System.out.println("El precio debe ser mayor que 0.");
            }
        } while (precio <= 0);
        return precio;
    }

    public static int pedirMonitor() { //Hacemos el método para pedirle al usuario el monitor, que debe ser mayor que 14
        Scanner entrada = new Scanner(System.in);
        int monitor;
        do {
            System.out.println("Introduce el tamaño del monitor:");
            monitor = entrada.nextInt();
            if (monitor <= 14) {
                System.out.println("El tamaño debe ser mayor que 14.");
            }
        } while (monitor <= 14);
        return monitor;
    }

    public static String pedirTeclado() { //Hacemos el método para pedirle al usuario el teclado
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el modelo del teclado:");
        return entrada.nextLine();
    }

    public static String pedirRaton() { //Hacemos el método para pedirle al usuario el ratón
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el modelo del ratón:");
        return entrada.nextLine();
    }

    public static String pedirMarca() { //Hacemos el método para pedirle al usuario la marca
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce la marca:");
        return entrada.nextLine();
    }

    public static int pedirPantalla() { //Hacemos el método para pedirle al usuario la pantalla
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el tamaño de la pantalla:");
        return entrada.nextInt();
    }

    public static int pedirPeso() { //Hacemos el método para pedirle al usuario el peso
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el peso:");
        return entrada.nextInt();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Parametrizados
        Servidor s1= new Servidor(pedirRam(), pedirDisco(), pedirProcesador(), pedirGrafica(), pedirPrecio(), pedirMonitor(), pedirTeclado(), pedirRaton());
        Servidor s2= new Servidor(pedirRam(), pedirDisco(), pedirProcesador(), pedirGrafica(), pedirPrecio(), pedirMonitor(), pedirTeclado(), pedirRaton());
        
        Portatil p1= new Portatil(pedirRam(), pedirDisco(), pedirProcesador(), pedirGrafica(), pedirPrecio(), pedirMarca(), pedirPantalla(), pedirPeso());
        Portatil p2= new Portatil(pedirRam(), pedirDisco(), pedirProcesador(), pedirGrafica(), pedirPrecio(), pedirMarca(), pedirPantalla(), pedirPeso());
        
        
        //Por defecto con los setters
        Servidor s3= new Servidor();
        s3.setRam(pedirRam());
        s3.setDiscoD(pedirDisco());
        s3.setProcesador(pedirProcesador());
        s3.setGrafica(pedirGrafica());
        s3.setPrecio(pedirPrecio());
        s3.setMonitor(pedirMonitor());
        s3.setTeclado(pedirTeclado());
        s3.setRaton(pedirRaton());
        
        Portatil p3= new Portatil();
        p3.setRam(pedirRam());
        p3.setDiscoD(pedirDisco());
        p3.setProcesador(pedirProcesador());
        p3.setGrafica(pedirGrafica());
        p3.setPrecio(pedirPrecio());
        p3.setMarca(pedirMarca());
        p3.setPantalla(pedirPantalla());
        p3.setPeso(pedirPeso());
        
        //Mostramos los resultados
        
        System.out.println("Servidor 1: " + s1.toString());
        System.out.println("Servidor 2: " + s2.toString());
        System.out.println("Servidor 3: " + s3.toString());
        System.out.println("Portátil 1: " + p1.toString());
        System.out.println("Portátil 2: " + p2.toString());
        System.out.println("Portátil 3: " + p3.toString());
    }

}
