/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio15t5;

/**
 *
 * @author Alicia
 */
public class Direccion {
    private String calle;
    private int numero;
    private int piso;
    private String ciudad;
    
    //Por defecto
    public Direccion(){
        calle="";
        numero=0;
        piso=0;
        ciudad="";
    }
    
    //Parametrizado
    public Direccion(String calle, int numero, int piso, String ciudad){
        this.calle=calle;
        this.numero=numero;
        this.piso=piso;
        this.ciudad=ciudad;
    }
    
    //Getters y seters
    public void setCalle(String calle){
        this.calle=calle;
    }
    
    public void setNumero(int numero){
        this.numero=numero;
    }
    
    public void setPiso(int piso){
        this.piso=piso;
    }
    
    public void setCiudad(String ciudad){
        this.ciudad=ciudad;
    }
    
    public String getCalle(){
        return calle;
    }
    
    public int getNumero(){
        return numero;
    }
    
    public int getPiso(){
        return piso;
    }
    
    public String getCiudad(){
        return ciudad;
    }
    
    //To string
    @Override
    public String toString(){
        return "\nDirección: \n Calle: " + calle + "\n Número: " + numero + "\n Piso: " + piso + "\n Ciudad: " + ciudad;
    }
}
