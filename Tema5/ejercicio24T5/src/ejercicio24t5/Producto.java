/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24t5;

/**
 *
 * @author Alicia
 */
public class Producto {
    private String caducidad;
    private String lote;
    
    //Por defecto
    public Producto(){
        caducidad="";
        lote="";
    }
    
    //Parametrizado
    public Producto(String caducidad, String lote){
        this.caducidad=caducidad;
        this.lote=lote;
    }
    
    //Getters y setters
    public void setCaducidad(String caducidad){
        this.caducidad=caducidad;
    }
    
    public void setLote(String lote){
        this.lote=lote;
    }
    
    public String getCaducidad(){
        return caducidad;
    }
    
    public String getLote(){
        return lote;
    }
    
    //To string
    @Override
    public String toString(){
        return "Caducidad: " + caducidad + ", Lote:" + lote;
    }
}
