/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25t5;

/**
 *
 * @author Alicia
 */
public class Portatil extends Ordenador{ //extends para determinar que hereda de Ordenador, después llamaremos con "super"
    private String marca;
    private int pantalla;
    private int peso;
    
    //Por defecto
    public Portatil(){
        super();
        marca="";
        pantalla=0;
        peso=0;
    }
    
    //Parametrizado
    public Portatil( int ram, int discoD, String procesador, String grafica, float precio, String marca, int pantalla, int peso){
        super(ram, discoD, procesador, grafica, precio);
        this.marca=marca;
        this.pantalla=pantalla;
        this.peso=peso;
    }
    
    //Getters y setters
    public void setMarca(String marca){
        this.marca=marca;
    }
    
    public void setPantalla(int pantalla){
        this.pantalla=pantalla;
    }
    
    public void setPeso(int peso){
        this.peso=peso;
    }
    
    public String getMarca(){
        return marca;
    }
    
    public int getPantalla(){
        return pantalla;
    }
    
    public int getPeso(){
        return peso;
    }
    
    //To string
    @Override
    public String toString(){
        return super.toString() + ", Marca: " + marca + ", Tamaño de pantalla: " + pantalla + ", Peso: " + peso;
    }
}
