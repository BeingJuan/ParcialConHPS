/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author JuanA
 */
public class EstudianteConBeca extends Estudiante {
    private double beneficio;
    
    public EstudianteConBeca(int codigo, String nombre, double notaDesarrollo, double notaMatematica, double beneficio){
        super(codigo, nombre, notaDesarrollo, notaMatematica);
        this.beneficio = beneficio;
}
    @Override
    public double calcularDefinitiva(){
        return super.calcularDefinitiva() + beneficio;
    }
}
