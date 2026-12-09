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
    
    private static final double IVA = 1.21d;
    
    private static int numeroReservas;
    
    private double precioPorHora = 20.00d;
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

    public double calcularPrecio(int horas){
        double precioFinal = horas * precioPorHora * IVA;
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
