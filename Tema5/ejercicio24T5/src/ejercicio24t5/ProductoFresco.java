/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24t5;

/**
 *
 * @author Alicia
 */
public class ProductoFresco extends Producto { //extends para determinar que hereda de Producto, después llamaremos con "super"
    private String envasado;
    private String paisOrigen;
    
    //Por defecto
    public ProductoFresco(){
        super();
        envasado="";
        paisOrigen="";
    }
    
    //Parametrizado
    public ProductoFresco(String caducidad, String lote, String envasado, String paisOrigen){
        super(caducidad, lote);
        this.envasado=envasado;
        this.paisOrigen=paisOrigen;
    }
    
    //Getters y setters
    public void setEnvasado(String envasado){
        this.envasado=envasado;
    }
    
    public void setPais(String paisOrigen){
        this.paisOrigen=paisOrigen;
    }
    
    public String getEnvasado(){
        return envasado;
    }
    
    public String getPais(){
        return paisOrigen;
    }
    
    //To string
    @Override
    public String toString(){
        return super.toString() + ", Fecha de envase: " + envasado + ", País de origen: " + paisOrigen;
    }
}
