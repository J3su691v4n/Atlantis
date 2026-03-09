/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.atlantis1;

import java.util.Scanner;
import model.Ninja;
import model.Rangomission;
import model.mission;
import service.Aldea;

/**
 *
 * @author JESUS IVAN
 */
public class Atlantis1 {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            Aldea konoha = new Aldea("Konoha");
            
            System.out.println("=== Registro de Misión ===");
            
            System.out.print("Descripción de la misión: ");
            String descripcion = sc.nextLine();
            
            System.out.print("Rango (D, C, B, A): ");
            Rangomission rango = Rangomission.valueOf(sc.nextLine().toUpperCase());
            
            mission mision = new mission(descripcion, rango);
            
            System.out.print("¿Cuantos ninjas agregaras? ");
            int cantidad = sc.nextInt();
            sc.nextLine(); // limpiar buffer
            
            for (int i = 0; i < cantidad; i++) {
                
                System.out.println("Ninja #" + (i + 1));
                
                System.out.print("Nombre: ");
                String nombre = sc.nextLine();
                
                System.out.print("Rango (Genin/Chunin): ");
                String rangoNinja = sc.nextLine();
                
                System.out.print("Chakra: ");
                int chakra = sc.nextInt();
                sc.nextLine();
                
                Ninja ninja = new Ninja(nombre, rangoNinja, chakra);
                mision.agregarNinja(ninja);
            }
            
            System.out.print("¿Completar misión? (s/n): ");
            String completar = sc.nextLine();
            
            if (completar.equalsIgnoreCase("s")) {
                mision.completarMission();
            }
            
            konoha.agregarmission(mision);
            
            System.out.println("\n=== RESULTADO FINAL ===");
            konoha.mostrarMissiones();
        }
    }
}