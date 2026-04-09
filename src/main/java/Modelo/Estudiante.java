/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author JuanA
 */
public class Estudiante {

    protected int codigo;
    protected String nombre;
    protected double notaDesarrollo;
    protected double notaMatematica;

    public Estudiante(int codigo, String nombre,
                      double notaDesarrollo,
                      double notaMatematica) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.notaDesarrollo = notaDesarrollo;
        this.notaMatematica = notaMatematica;
    }

    public double calcularDefinitiva() {
        return (notaDesarrollo * 0.55) + (notaMatematica * 0.45);
    }

    public boolean aprueba(){
        return calcularDefinitiva()>=3.5;
    }

    public void incrementarDesarrollo(double incremento){
            notaDesarrollo+=incremento;
if (notaDesarrollo >5.0){
    notaDesarrollo=5.0;
        }
    }

    public void setNotaMatematica(double nuevaNota) {
        if (nuevaNota >=0 && nuevaNota<=5.0){
            notaMatematica=nuevaNota;
        }   
    }

    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getDefinitiva() { return calcularDefinitiva(); }

    public double getNotaDesarrollo(){
            return notaDesarrollo;
    }
    public double getNotaMatematica(){
            return notaMatematica;
        }
}


