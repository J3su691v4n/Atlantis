/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author JESUS IVAN
 */
public class Ninja {
    
    private final String nombre;
     private final String rango;
      private final int chakra; 
      private int experiencia;

    public Ninja(String nombre, String rango, int chakra) {
        this.nombre = nombre;
        this.rango = rango;
        this.chakra =chakra;
        this.experiencia=0;
    }

    public int calcularPoder(){
        if(rango.equalsIgnoreCase ("Chunin")){
        
            return chakra*2+experiencia;
    }
          return chakra+experiencia;
    
}
    public void ganarExperiencia (int puntos){
        experiencia+=puntos;
    }
      public String getnombre(){
          return nombre;
      }
      public void mostrarinfo (){
          System.out.println(
    nombre +
    " | Rango: " + rango +
    " | Chakra: " + chakra +
    " | Experiencia: " + experiencia +
    " | Poder: " + calcularPoder()
);
      }
}
