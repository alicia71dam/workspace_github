/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio12t5;

/**
 *
 * @author Alicia
 */
public class Triangulo {
    private float cateto1;
    private float cateto2;
    
    //Por defecto
    public Triangulo(){
        cateto1=0;
        cateto2=0;
    }
    
    //Parametrizado
    public Triangulo(float cateto1, float cateto2){
        this.cateto1=cateto1;
        this.cateto2=cateto2;
    }
    
    //Getters y setters
    public void setCateto1(float cateto1){
        this.cateto1=cateto1;
    }
    
    public void setCateto2(float cateto2){
        this.cateto1=cateto2;
    }
    
    public float getCateto1(){
        return cateto1;
    }
    
    public float getCateto2(){
        return cateto2;
    }
    
    //To string
    @Override
    public String toString(){
        return "Cateto 1: " + cateto1 + ", Cateto 2: " + cateto2;
    }
}
