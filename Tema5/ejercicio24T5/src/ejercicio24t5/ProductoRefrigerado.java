/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24t5;

/**
 *
 * @author Alicia
 */
public class ProductoRefrigerado extends Producto { //extends para determinar que hereda de Producto, después llamaremos con "super"
    private int codSuperv;
    
    //Por defecto
    public ProductoRefrigerado(){
        super();
        codSuperv=0;
    }
    
    //Parametrizado
    public ProductoRefrigerado(String caducidad, String lote, int codSuperv){
        super(caducidad, lote);
        this.codSuperv=codSuperv;
    }
    
    //Getters y setters
    public void setCodigo(int codSuperv){
        this.codSuperv=codSuperv;
    }
    
    public int getCodigo(){
        return codSuperv;
    }
    
    //To string
    @Override
    public String toString(){
        return super.toString() + ", Código del organismo de supervisión alimentaria: " + codSuperv;
    }
}
