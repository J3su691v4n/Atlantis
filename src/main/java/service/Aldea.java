/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author JESUS IVAN
 */

import java.util.ArrayList;
import model.mission;
public class Aldea {
    private final String nombre;
    private final ArrayList<mission> missiones;

    public Aldea(String nombre) {
        this.nombre = nombre;
        missiones= new ArrayList<>();   
    }
  public void agregarmission (mission m){
      missiones.add(m);
  }
    public void mostrarMissiones(){
        System.out.println ("Aldea: "+nombre);
        for (mission m:missiones){
            m.mostrarMission();
            System.out.println ("----------");
            
        }
    }

}
