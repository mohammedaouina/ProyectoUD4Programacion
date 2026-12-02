/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectosportgest;

/**
 *
 * @author usumaniana
 */
public class Instalacion {
    
    
    private static final double IVA = 1.21d;
    
    private static int numeroInstalaciones;
    private static double PRECIO_POR_HORA = 20.00d;
    
    private String nombre;
    private boolean disponible;
    private Tipo tipoInstalacion;

    public Instalacion(String nombre, boolean disponible, Tipo tipoInstalacion) {
        this.nombre = nombre;
        this.disponible = disponible;
        this.tipoInstalacion = tipoInstalacion;
        numeroInstalaciones++;
    }
    
    @Override
    public String toString() {
        return "Instalación:" + "\nNombre: " + nombre + "\nDisponible: " + disponible + "\nTipo: " + tipoInstalacion;
    }

    public static double getPRECIO_POR_HORA() {
        return PRECIO_POR_HORA;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public Tipo getTipoInstalacion() {
        return tipoInstalacion;
    }

    public static double getIVA() {
        return IVA;
    }

    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public static double setPrecioHora(double PRECIO_POR_HORA) {
        if (PRECIO_POR_HORA >= 0) {
            Instalacion.PRECIO_POR_HORA = PRECIO_POR_HORA;
        } else {
            System.out.println("La cantidad debe ser superior a 0");
        }
        return PRECIO_POR_HORA;
    }
    
    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }

    public void setTipoInstalacion(Tipo tipoInstalacion) {
        this.tipoInstalacion = tipoInstalacion;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    public void mostrarInformacion(){
        System.out.println("Instalación:" + "\nNombre: " + nombre + "\nDisponible: " + disponible + "\nTipo: " + tipoInstalacion);
    }
    
    public double calcularPrecio(int horas){
        double precioFinal = horas * PRECIO_POR_HORA * IVA;
        return precioFinal;
    }
    
    
    
    
}
