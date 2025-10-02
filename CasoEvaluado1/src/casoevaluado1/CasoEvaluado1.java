/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package casoevaluado1;

import javax.swing.JOptionPane;

/**
 *
 * @author Laboratorio
 */
public class CasoEvaluado1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        ///Pongo cuales datos voy a usar
        String nombre;
        String apellido;
        String lectura;
        double salario;

        ///Pido y muestro datos
        nombre = JOptionPane.showInputDialog("Digite su nombre: ");
        apellido = JOptionPane.showInputDialog("Digite su apellido: ");
        lectura = JOptionPane.showInputDialog("Digite su salario: ");
        salario = Double.parseDouble(lectura);
        JOptionPane.showMessageDialog(null, "El nombre de la persona es" + nombre + "Su apellido es:" + apellido + "Y su salario es" + salario);

        if (salario <= 922000) {
            System.out.println("Su salario es:" + salario);
            if ((salario > 922000) && (salario <= 1352000)) {
                System.out.println("Su salario es:" + salario + salario);
            }

        }

        
        JOptionPane.showMessageDialog(null, "Su nombre es:" + nombre);
    }
    
}