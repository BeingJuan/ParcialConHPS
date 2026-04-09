/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Modelo;
/**
 *
 * @author JuanA
 */

public class GestionDeCursos {

    private Estudiante[] estudiantes;
    private int cantidad;

    public GestionDeCursos(int cantidad) {
        estudiantes = new Estudiante[cantidad];
        this.cantidad=0;
    }

    public void agregarEstudiante(Estudiante e) {
        estudiantes[cantidad] = e;
        cantidad++;
    }
        public void ordenPorDefinitiva() {

        for (int i = 0; i < cantidad - 1; i++) {
            for (int j = 0; j < cantidad - 1 - i; j++) {

                if (estudiantes[j].getDefinitiva() >
                    estudiantes[j + 1].getDefinitiva()) {

                    Estudiante aux = estudiantes[j];
                    estudiantes[j] = estudiantes[j + 1];
                    estudiantes[j + 1] = aux;
                }
            }
        }
    }
              public Estudiante[] getEstudiantes() {
        return estudiantes;
    }

    public int getCantidad() {
        return cantidad;
    }
    public void agregarEstudiante(int codigo, String nombre,
                              double nd, double nm) {

    Estudiante e = new Estudiante(codigo, nombre, nd, nm);
    agregarEstudiante(e);
}
    public void agregarEstudiante(int codigo, String nombre,
                              double nd, double nm, double beneficio) {

    Estudiante e = new EstudianteConBeca(codigo, nombre, nd, nm, beneficio);
    agregarEstudiante(e);
    }
}