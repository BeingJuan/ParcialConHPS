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
    public class GestionDeCursosTest {

        @Test
        public void testAgregarEstudiante() {
            GestionDeCursos curso = new GestionDeCursos(2);
            Estudiante e = new Estudiante(1, "Juan Andrés", 4.0, 3.0);

            curso.agregarEstudiante(e);

            assertEquals(1, curso.getCantidad());
            assertEquals("Juan Andrés", curso.getEstudiantes()[0].getNombre());
        }

        @Test
        public void testOrdenarPorDefinitiva() {
            GestionDeCursos curso = new GestionDeCursos(2);

            Estudiante e1 = new Estudiante(1, "Juan Andrés", 4.0, 3.0); 
            Estudiante e2 = new Estudiante(2, "Sofía", 5.0, 4.0);  

            curso.agregarEstudiante(e2);
            curso.agregarEstudiante(e1);

            curso.ordenPorDefinitiva();

            assertEquals("Juan Andrés", curso.getEstudiantes()[0].getNombre());
            assertEquals("Sofía", curso.getEstudiantes()[1].getNombre());
        }

        @Test
        public void testGetCantidad() {
            GestionDeCursos curso = new GestionDeCursos(3);
            assertEquals(0, curso.getCantidad());
        }

        @Test
        public void testGetEstudiantes() {
            GestionDeCursos curso = new GestionDeCursos(1);
            Estudiante e = new Estudiante(1, "Juan Andrés", 4.0, 3.0);
            curso.agregarEstudiante(e);

            assertNotNull(curso.getEstudiantes());
            assertEquals(1, curso.getEstudiantes()[0].getCodigo());
        }
    }

