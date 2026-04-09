/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
/**
 *
 * @author JuanA
 */
public class EstudianteTest{

    @Test
    public void testCalcularDefinitiva() {
        Estudiante e = new Estudiante(1, "Juan Andrés", 4.0, 3.0);
        double definitiva = e.getDefinitiva();
        assertEquals(3.55, definitiva, 0.001);
    }

    @Test
    public void testAprueba() {
        Estudiante e = new Estudiante(1, "Juan Andrés", 4.0, 3.0);
        assertTrue(e.aprueba());
    }

    @Test
    public void testNoAprueba() {
        Estudiante e = new Estudiante(2, "Sofía", 2.0, 2.0);
        assertFalse(e.aprueba());
    }

    @Test
    public void testIncrementarDesarrolloNormal() {
        Estudiante e = new Estudiante(1, "Juan Andrés", 4.0, 3.0);
        e.incrementarDesarrollo(0.5);
        assertEquals(4.5, e.getNotaDesarrollo(), 0.001);
    }

    @Test
    public void testIncrementarDesarrolloNoSuperaCinco() {
        Estudiante e = new Estudiante(1, "Juan Andrés", 4.8, 3.0);
        e.incrementarDesarrollo(0.5);
        assertEquals(5.0, e.getNotaDesarrollo(), 0.001);
    }

    @Test
    public void testSetNotaMatematicaValida() {
        Estudiante e = new Estudiante(1, "Juan Andrés", 4.0, 3.0);
        e.setNotaMatematica(4.5);
        assertEquals(4.5, e.getNotaMatematica(), 0.001);
    }

    @Test
    public void testSetNotaMatematicaInvalida() {
        Estudiante e = new Estudiante(1, "Juan Andrés", 4.0, 3.0);
        e.setNotaMatematica(6.0);
        assertEquals(3.0, e.getNotaMatematica(), 0.001);
    }

    @Test
    public void testGetCodigo() {
        Estudiante e = new Estudiante(10, "Felipe", 3.0, 3.0);
        assertEquals(10, e.getCodigo());
    }

    @Test
    public void testGetNombre() {
        Estudiante e = new Estudiante(10, "Felipe", 3.0, 3.0);
        assertEquals("Felipe", e.getNombre());
    }
}

