/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author carlo
 */
public class fraccion {
 // atriburos
    public int numerador;
    public int denominador;
    public String tipodefraccion;
 
    @Override
    public String toString() {
         return numerador+ "/" +denominador;
    }
}
