/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.semana.pkg15;
import java.util.HashMap;
/**
 *
 * @author Mauricio
 */
public class TareaSemana15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      HashMap<String, Double> estudiantes = new HashMap<>();

        // Agregar datos
        estudiantes.put("Ana", 9.50);
        estudiantes.put("Luis", 8.50);
        estudiantes.put("Carlos", 7.85);

        // Mostrar datos
        System.out.println("Ana: " + estudiantes.get("Ana"));
        System.out.println("Luis: " + estudiantes.get("Luis"));
        System.out.println("Carlos: " + estudiantes.get("Carlos"));

        // Eliminar un dato
        estudiantes.remove("Carlos");

        // Mostrar después de eliminar
        System.out.println("Despues de eliminar:");
        System.out.println("Ana: " + estudiantes.get("Ana"));
        System.out.println("Luis: " + estudiantes.get("Luis"));
        System.out.println("Carlos: " + estudiantes.get("Carlos"));
        System.out.println("Carlos fue eliminado");
        }
    }

    
    

