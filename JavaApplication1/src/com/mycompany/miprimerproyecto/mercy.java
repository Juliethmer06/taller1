/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.miprimerproyecto;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author DELL
 */
public class mercy {
    public static void main(String[] args) {
        // Importar scanner rapidamente
        java.util.Scanner sc = new java.util.Scanner(System.in);
        
        // Definir Array List de las notas - Integer
        List<Integer> notasEstudiante = new ArrayList<>();
        // Definir Array List de ponderacion - Double
        List<Double> ponderaciones = new ArrayList<>();
        // Primera nota y segunda nota valen 30%, tercera nota vale 40%
        ponderaciones.add(0.3); ponderaciones.add(0.3); ponderaciones.add(0.4);
        
        // Bienvenida al usuuario
        System.out.println("Bienvenido. A continuación vas a calcular la nota definitiva de un estudiante o más segun tu decidas:");
        
        // Boolean para controlar el bucle principal
        boolean continuar = true;
        
        // Bucle principal
        while (continuar) {
            // Pedir y guardar nombre del estudiante
            System.out.print("Ingresa el nombre del estudiante: ");
            String nombreEst = sc.nextLine();
            // Ingresar notas en el array list con un for
            for (int i = 0; i < 3; i++) {
                System.out.print("Ingrese la nota del corte " + (i + 1) + ": ");
                notasEstudiante.add(sc.nextInt());
            }
                        
            // Imprimir nota final con el nombre del estudiante
            double notaFinal = calcularNotaFinal(notasEstudiante, ponderaciones);
            System.out.println("La nota final del estudiante " + nombreEst + " es: " + notaFinal);
            
            // Imprimir si aprueba, habilita o reprueba
            if (notaFinal >= 60.0) {
                System.out.println("Aprueba...");
            } else if (notaFinal >= 40.0) {
                System.out.println("Habilita...");
            } else {
                System.out.println("Reprueba...");
            }
            sc.nextLine();
            
            // Preguntar si quiere continuar con otro estudiante
            continuar = continuar(sc); // Llama a continuar para comprobar si quiere seguir calculando
            if (continuar) {
                System.out.println("Vamos con otro estudiante...");
                // Limpia el array list de las notas
                notasEstudiante = new ArrayList<>();
                continue;
            } else {
                // Se despide y rompe el bucle
                System.out.print("¡¡Gracias por usar mi sistema!!");
                break;
            }
        }
    }
    
    // Calcular ponderacion de notas calcularNotaPonderada(100, 0.3) { return 30.0 }
    public static double calcularNotaPonderada(int nota, double ponderacion) {
        return nota * ponderacion; // Devuelve nota * ponderacion
    }
    
    // Calcular la nota defeinitiva con su ponderacion
    public static double calcularNotaFinal(List<Integer> notas, List<Double> ponderaciones) {
        double notaFinal = 0.0;
        // Para cada nota en la lista de notas, asigna una ponderacion
        for (int indicePonderacion = 0; indicePonderacion < ponderaciones.size(); indicePonderacion++) {
            // Llama a la funcion y calcula la ponderacion de la nota
            double notaParcial = calcularNotaPonderada(notas.get(indicePonderacion), ponderaciones.get(indicePonderacion));  
            notaFinal += notaParcial; // Suma las notas ponderadas a la nota final
            System.out.println("Nota ponderada del corte " + (indicePonderacion + 1) + ": " + notaParcial);         
        }
        
        return notaFinal; // Devuelve notaFinal
    }
    
    public static boolean continuar(java.util.Scanner sc) {
        // Terminar programa
        System.out.println("¿Deseas calcular la definitiva de otro estudiante? (si - cualquier tecla para no): ");
        String respuesta = sc.nextLine();
        if (respuesta.equalsIgnoreCase("si") || respuesta.equalsIgnoreCase("s")) {
            return true;
        } 
        
        return false;
    }
}   

         