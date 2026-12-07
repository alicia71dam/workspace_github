/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24t5;

/**
 *
 * @author Alicia
 */
public class ProductoCongelado extends Producto { //extends para determinar que hereda de Producto, después llamaremos con "super"
    private int temp;
    
    //Por defecto
    public ProductoCongelado(){
        super();
        temp=0;
    }
    
    //Parametrizado
    public ProductoCongelado(String caducidad, String lote, int temp){
        super(caducidad, lote);
        this.temp=temp;
    }
    
    //Getters y setters
    public void setTemp(int temp){
        this.temp=temp;
    }
    
    public int getTemp(){
        return temp;
    }
    
    //To string
    @Override
    public String toString(){
        return super.toString() + ", Temperatura de congelación recomendada: " + temp + "ºC";
    }
}
