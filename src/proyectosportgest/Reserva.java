/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectosportgest;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author usumaniana
 */
public class Reserva {
     
    private static int numeroReservas;
    
    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;

    public Reserva(String codigo, String nombreCliente, Instalacion instalacion, LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
        numeroReservas++;
    }

    @Override
    public String toString() {
        return "Reserva" 
                + "Precio por hora: " + Instalacion.getPrecioPorHora()
                + "\nCódigo: " + codigo
                + "\nNombre cliente: " + nombreCliente
                + "\nInstalacion: " + instalacion
                + "\nFecha: " + fecha
                + "\nHora inicio: " + horaInicio
                + "\nDuración: " + duracion;
    }
    
    public double calcularPrecio(int horas){
        double precioFinal = horas * Instalacion.getPrecioPorHora() * Instalacion.getIVA();
        return precioFinal;
    }
    
    public String mostrarInformacion(){
        return "Reserva:"
                + "\nCódigo de la reserva: " + this.codigo 
                + "\nNombre del cliente: " + this.nombreCliente 
                + "\nInstalación: " + this.instalacion.mostrarInformacion()
                + "\nFecha de la reserva: " + this.fecha 
                + "\nHora del inicio: " + this.horaInicio
                + "\nDuraci de la reserva: " + this.duracion;
    }
    

    
    
}
