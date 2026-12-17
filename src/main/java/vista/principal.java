/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author carlo
 */
import modelo.fraccion;

public class principal {
    public static void main(String[] args) {
        /*fraccion f1 = new fraccion();
        f1.numerador =3;
        f1.denominador =5;
        f1.tipodefraccion ="propia";
        
        System.out.println(f1.numerador);
        System.out.println(f1.denominador);
        System.out.println(f1.tipodefraccion);*/
        
        
        fraccion f2 = new fraccion();
        f2.numerador = 10;
        f2.denominador = 5;
        f2.tipodefraccion = "impropia";

        System.out.println(f2.numerador);
        System.out.println(f2.denominador);
        System.out.println(f2.tipodefraccion);
        System.out.println(f2);
      
    }
}