/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25t5;

/**
 *
 * @author Alicia
 */
public class Ordenador {
    private int ram;
    private int discoD;
    private String procesador;
    private String grafica;
    private float precio;
    
    //Por defecto
    public Ordenador(){
        ram=0;
        discoD=0;
        procesador="";
        grafica="";
        precio=0f;
    }
    
    //Parametrizado
    public Ordenador(int ram, int discoD, String procesador, String grafica, float precio){
        this.ram=ram;
        this.discoD=discoD;
        this.procesador=procesador;
        this.grafica=grafica;
        this.precio=precio;
    }
    
    //Getters y setters
    public void setRam(int ram){
        this.ram=ram;
    }
    
    public void setDiscoD(int discoD){
        this.discoD=discoD;
    }
    
    public void setProcesador(String procesador){
        this.procesador=procesador;
    }
    
    public void setGrafica(String grafica){
        this.grafica=grafica;
    }
    
    public void setPrecio (float precio){
        this.precio=precio;
    }
    
    public int getRam(){
        return ram;
    }
    
    public int getDiscoD(){
        return discoD;
    }
    
    public String getProcesador(){
        return procesador;
    }
    
    public String getGrafica(){
        return grafica;
    }
    
    public float getPrecio(){
        return precio;
    }
    
    //To String
    @Override
    public String toString(){
    return "Cantidad memoria RAM: " + ram + ", Capacidad disco duro: " + discoD + ", Modelo de procesador: " + procesador + ", modelo de tarjeta gráfica: " + grafica + ", Precio: " + precio;
}
}
