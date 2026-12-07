/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio15t5;

/**
 *
 * @author Alicia
 */
public class Empleado {
    private String nombre;
    private int salario;
    private Direccion direccion;
    
    //Por defecto
    public Empleado(){
        nombre="";
        salario=0;
        direccion= new Direccion();
    }
    
    //Parametrizado
    public Empleado(String nombre, int salario, Direccion direccion){
        this.nombre=nombre;
        this.salario=salario;
        this.direccion=direccion;
    }
    
    //Getters y setters
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    
    public void setSalario(int salario){
        this.salario=salario;
    }
    
    public void setDireccion(Direccion direccion){
        this.direccion=direccion;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public int getSalario(){
        return salario;
    }
    
    public Direccion getDireccion(){
        return direccion;
    }
    
    //To string
    @Override
    public String toString(){
        return "Nombre: " + nombre + "\nSalario: " + salario + direccion.toString();
    }
}
