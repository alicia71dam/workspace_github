/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25t5;

/**
 *
 * @author Alicia
 */
public class Servidor extends Ordenador{ ////extends para determinar que hereda de Ordenador, después llamaremos con "super"
    private float monitor;
    private String teclado;
    private String raton;
    
    //Por defecto
    public Servidor(){
        super();
        monitor=0;
        teclado="";
        raton="";
    }
    
    //Parametrizado
    public Servidor( int ram, int discoD, String procesador, String grafica, float precio, float monitor, String teclado, String raton){
        super(ram, discoD, procesador, grafica, precio);
        this.monitor=monitor;
        this.teclado=teclado;
        this.raton=raton;
    }
    
    //Getters y setters
    public void setMonitor(float monitor){
        this.monitor=monitor;
    }
    
    public void setTeclado(String teclado){
        this.teclado=teclado;
    }
    
    public void setRaton(String raton){
        this.raton=raton;
    }
    
    public float getMonitor(){
        return monitor;
    }
    
    public String getTeclado(){
        return teclado;
    }
    
    public String getRaton(){
        return raton;
    }
    
    //To string
    @Override
    public String toString(){
        return super.toString() + ", Tamaño del monitor: " + monitor + ", Modelo de teclado: " + teclado + ", Modelo de ratón: " + raton;
    }
}
