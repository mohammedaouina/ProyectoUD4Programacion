/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectosportgest;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author usumaniana
 */
public class ProyectoSportGest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("------------------------");
        Instalacion ins1 = new Instalacion("Alcazar", Tipo.FUTBOL, 19.99);
        System.out.println(ins1);
        System.out.println("------------------------");
        Instalacion ins2 = new Instalacion("Criptana", Tipo.BASKET, 14.99);
        System.out.println(ins2);
        System.out.println("------------------------");
        Instalacion ins3 = new Instalacion("Tomelloso", Tipo.FUTSAL, 19.99);
        System.out.println(ins3);
        System.out.println("------------------------");
        
        System.out.println(ins1.calcularPrecio(3));
        
        Instalacion ins4 = new Instalacion(ins1);
        System.out.println(ins4);
        
        LocalDate fechaAhora = LocalDate.now();
        LocalTime horaAhora = LocalTime.now();
        Reserva res1 = new Reserva("1234", "Álvaro", ins1, fechaAhora, horaAhora, 5);
        
        System.out.println(res1);
    }
    
}
