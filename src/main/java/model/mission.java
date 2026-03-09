/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

/**
 *
 * @author JESUS IVAN
 */
public class mission {
    private static int contador=0;
       private static int id;
            private final String descripcion;
             private final Rangomission rango;
              private final ArrayList<Ninja> equipo;
                private boolean completada;

    public mission(String descripcion, Rangomission rango) {
        mission.id=++contador;
        this.descripcion = descripcion;
        this.rango = rango;
        this.equipo=new ArrayList<>();
        this.completada=false;
    }
    public void agregarNinja(Ninja ninja){
        equipo.add(ninja);
    }
               
    public void completarMission(){
        if (!completada){
            completada=true;
            for (Ninja n:equipo){
                n.ganarExperiencia(50);
            }
        }
    }
    
        public void mostrarmission(){
        System.out.println ("Mission ID: "+id);  
         System.out.println ("Descripcion ID: "+descripcion); 
            System.out.println ("Rango : "+rango); 
            System.out.println ("Estado : "+(completada ? "Completada":"Pendiente")); 
             System.out.println ("Equipo: ");
             for (Ninja n: equipo){
                 n.mostrarinfo();
             }
        }

    public void mostrarMission() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    }
