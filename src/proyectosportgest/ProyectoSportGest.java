/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectosportgest;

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
        Instalacion ins1 = new Instalacion("Alcazar", true, Tipo.FUTBOL);
        System.out.println(ins1);
        System.out.println("------------------------");
        Instalacion ins2 = new Instalacion("Criptana", true, Tipo.BASKET);
        System.out.println(ins2);
        System.out.println("------------------------");
        Instalacion ins3 = new Instalacion("Tomelloso", true, Tipo.FUTSAL);
        System.out.println(ins3);
        System.out.println("------------------------");
        
        System.out.println(ins1.calcularPrecio(3));
        
        System.out.println(Instalacion.setPrecioHora(19.99));
        System.out.println(Instalacion.getPRECIO_POR_HORA());
        
        
    }
    
}
