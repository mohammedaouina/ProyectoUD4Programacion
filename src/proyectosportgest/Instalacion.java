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

    public static final double IVA = 1.21d;

    private static int numeroInstalaciones;
    public static double precioPorHora = 20.00d;
    
    private String nombre;
    private boolean disponible;
    private Tipo tipoInstalacion;

    public Instalacion(String nombre, boolean disponible, Tipo tipoInstalacion, double precioPorHora) {
        this.nombre = nombre;
        this.disponible = disponible;
        this.tipoInstalacion = tipoInstalacion;
        this.precioPorHora = precioPorHora;
        numeroInstalaciones++;
    }

    public Instalacion(String nombre, Tipo tipoInstalacion, double precioPorHora) {
        this.nombre = nombre;
        this.disponible = true;
        this.tipoInstalacion = tipoInstalacion;
        this.precioPorHora = precioPorHora;
        numeroInstalaciones++;
    }

    public Instalacion(Instalacion original) {
        this.nombre = original.nombre;
        this.disponible = original.disponible;
        this.tipoInstalacion = original.tipoInstalacion;
        this.precioPorHora = original.precioPorHora;
        numeroInstalaciones++;
    }

    @Override
    public String toString() {
        return "Instalacion{" + "precioPorHora=" + precioPorHora + ", nombre=" + nombre + ", disponible=" + disponible + ", tipoInstalacion=" + tipoInstalacion + '}';
    }

    public static double getPrecioPorHora() {
        return precioPorHora;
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

    public double setPrecioHora(double nuevoPrecio) {
        if (nuevoPrecio >= 0) {
            this.precioPorHora = nuevoPrecio;
        } else {
            System.out.println("La cantidad debe ser superior a 0");
        }
        return precioPorHora;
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

    public String mostrarInformacion() {
        return "Instalación:"
                + "\nPrecio por hora: " + precioPorHora
                + "\nNombre: " + nombre 
                + "\nDisponible: " + disponible 
                + "\nTipo: " + tipoInstalacion;
    }

    public double calcularPrecio(int horas) {
        double precioFinal = horas * precioPorHora * IVA;
        return precioFinal;
    }

}
