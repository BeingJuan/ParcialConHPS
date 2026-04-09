/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.*;
import Vista.Vista;
/**
 *
 * @author JuanA
 */
public class ControladorDelPrograma {

    private Vista vista;

    public ControladorDelPrograma() {
        vista = new Vista();
    }
    public void iniciar() {

    int cantidad = vista.pedirCantidad();
    GestionDeCursos curso = new GestionDeCursos(cantidad);

    for (int i = 0; i < cantidad; i++) {
        Estudiante e = vista.pedirEstudiante();
        curso.agregarEstudiante(e);
    }

    curso.ordenPorDefinitiva();

    
   String resultado = "";

for (int i = 0; i < curso.getCantidad(); i++) {

    Estudiante e = curso.getEstudiantes()[i];

    resultado += "Codigo: " + e.getCodigo() +
                 " Nombre: " + e.getNombre() +
                 " Desarrollo: " + e.getNotaDesarrollo() +
                 " Matematica: " + e.getNotaMatematica() +
                 " Definitiva: " + e.getDefinitiva() +
                 " Estado: " + (e.aprueba() ? "Aprobado" : "No aprobó") +
                 "\n\n";
}

vista.mostrar(resultado);

    double limite = vista.pedirNotaLimite();

    for (int i = 0; i < curso.getCantidad(); i++) {

        Estudiante e = curso.getEstudiantes()[i];

        if (e.getDefinitiva() > limite) {

            vista.mostrar(
                "Codigo: " + e.getCodigo() +
                " Nombre: " + e.getNombre() +
                " Definitiva: " + e.getDefinitiva()
            );
        }
    }

    
    double incremento = vista.pedirIncremento();

    if (incremento >= 0.0 && incremento <= 0.5) {

        for (int i = 0; i < curso.getCantidad(); i++) {
            curso.getEstudiantes()[i].incrementarDesarrollo(incremento);
        }

        vista.mostrar("Incremento hecho");
    }

    
    int codigoBuscar = vista.pedirCodigoModificar();
    boolean encontrado = false;

    for (int i = 0; i < curso.getCantidad(); i++) {

        Estudiante e = curso.getEstudiantes()[i];

        if (e.getCodigo() == codigoBuscar) {

            double nuevaNota = vista.pedirNuevaNota();
            e.setNotaMatematica(nuevaNota);
            encontrado = true;
            vista.mostrar("Nota modificada.");
        }
    }

    if (!encontrado) {
        vista.mostrar("Estudiante no encontrado.");
        }
    String nuevaLista = "";

for (int i = 0; i < curso.getCantidad(); i++) {

    Estudiante e = curso.getEstudiantes()[i];

    nuevaLista += "Codigo: " + e.getCodigo() +
                  " Nombre: " + e.getNombre() +
                  " Desarrollo: " + e.getNotaDesarrollo() +
                  " Matematica: " + e.getNotaMatematica() +
                  " Definitiva: " + e.getDefinitiva() +
                  " Estado: " + (e.aprueba() ? "Aprobado" : "No aprobó") +
                  "\n\n";
}

vista.mostrar("Nueva lista:\n\n" + nuevaLista);
    }
}