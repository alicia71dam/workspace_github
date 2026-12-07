/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio24t5;

/**
 *
 * @author Alicia
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Creamos los objetos con el constructor parametrizado
        ProductoFresco tomate= new ProductoFresco("16/12/2026", "1256-A", "02/12/2026", "España");
        ProductoRefrigerado yogur= new ProductoRefrigerado("18/01/2027", "8540-D", 8596);
        ProductoCongelado helado =new ProductoCongelado("22/09/2027", "9638-C", 18);
        
        //Mostramos los resultados
        System.out.println("Tomate: " + tomate);
        System.out.println("Yogur: " + yogur);
        System.out.println("Helado: " + helado);
    }
    
}
