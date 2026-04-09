/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import Modelo.Estudiante;
import Modelo.EstudianteConBeca;
import javax.swing.*;
/**
 *
 * @author JuanA
 */
public class Vista { 

    public int pedirCantidad() {
        return Integer.parseInt(
        JOptionPane.showInputDialog("Cantidad de estudiantes: ")
        );
    }

    public Estudiante pedirEstudiante() {
           int tipo = Integer.parseInt(
               JOptionPane.showInputDialog("Tipo (1 = normal, 2 = Becado): ")
           );
           int codigo =Integer.parseInt(
               JOptionPane.showInputDialog("Codigo: ")
           );
           
           String nombre = JOptionPane.showInputDialog("Nombre: ");
    
         double nd = Double.parseDouble(
        JOptionPane.showInputDialog("Nota Desarrollo: ")
        );
        
         double nm = Double.parseDouble(
        JOptionPane.showInputDialog("Nota Matematica: ")
         );
        if (tipo==2){
             double Beneficio = Double.parseDouble(
            JOptionPane.showInputDialog("Beneficio: ")
             );
        return new EstudianteConBeca(codigo, nombre, nd, nm, Beneficio);
        }

        return new Estudiante(codigo, nombre, nd, nm);
    }

public void mostrar(String mensaje) {

    JTextArea textArea = new JTextArea(mensaje);
    JScrollPane scroll = new JScrollPane(textArea);

    textArea.setLineWrap(true);
    textArea.setWrapStyleWord(true);

    JOptionPane.showMessageDialog(null, scroll);
}
    
    public double pedirNotaLimite() {
        return Double.parseDouble(
    JOptionPane.showInputDialog("Ingrese nota limite (0.0 - 5.0): ")
        );
    }
    public double pedirIncremento() {
        return Double.parseDouble(
    JOptionPane.showInputDialog("Ingrese incremento (0.0 - 0.5): ")
        );
    }
    public int pedirCodigoModificar() {
        return Integer.parseInt(
    JOptionPane.showInputDialog("Ingrese codigo del estudiante a modificar: ")
        );
}

public double pedirNuevaNota() {
    return Double.parseDouble(
    JOptionPane.showInputDialog("Ingrese nueva nota de matematica: ")
    );
}
}

