/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio_colecciones_notas;

/**
 *
 * @author MyDELL
 */
import java.util.HashSet;
import java.util.HashMap;

public class Ejercicio_colecciones_notas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Codigo para el ingreso de nombres y notas de estudiantes
    //crear una lista de estudiantes Set /1 dato duplicado)
    HashSet<String> estudiantes = new HashSet();
        estudiantes.add("Jennyfer");
        estudiantes.add("Cristian");
        estudiantes.add("Cinthia");
        estudiantes.add("Jennyfer");
    //Asigna una nota en base a una llave (nombre)
    HashMap<String, Double> notas = new HashMap<>();
        notas.put("Jennyfer",10.0);
        notas.put("Cristian",9.50);
        notas.put("Cinthia",10.0);
    //Recorres cada estudiante del HashSet y extrae la nota del HashMap
    for (String e : estudiantes){
    System.out.println(e+": "+notas.get(e));
    
    }
     
    }
    
}
