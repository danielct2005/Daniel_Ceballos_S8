package cl.salmontt.ui;

import cl.salmontt.data.GestorEntidades;
import cl.salmontt.model.CentroCultivo;
import cl.salmontt.model.Empleado;
import javax.swing.JOptionPane;

public class SalmonttAppGUI {

    // Instanciamos el gestor
    private static GestorEntidades gestor = new GestorEntidades();

    public static void main(String[] args) {
        String[] opciones = {"Agregar Centro Cultivo", "Agregar Empleado", "Ver Reporte", "Salir"};
        int eleccion;

        do {
            eleccion = JOptionPane.showOptionDialog(
                    null,
                    "Bienvenido al Sistema de Gestión Salmontt de Daniel Ceballos\nSeleccione una opción:",
                    "SalmonttApp v2.0",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            switch (eleccion) {
                case 0: // Agregar Centro
                    ingresarCentro();
                    break;
                case 1: // Agregar Empleado
                    ingresarEmpleado();
                    break;
                case 2: // Ver Reporte
                    mostrarReporte();
                    break;
                case 3: // Salir
                    JOptionPane.showMessageDialog(null, "Cerrando sistema...");
                    break;
            }
        } while (eleccion != 3 && eleccion != -1);
    }

    private static void ingresarCentro() {
        try {
            String id = JOptionPane.showInputDialog("Ingrese ID del Centro:");
            String nombre = JOptionPane.showInputDialog("Ingrese Nombre del Centro:");
            int capacidad = Integer.parseInt(JOptionPane.showInputDialog("Capacidad (toneladas):"));
            String agua = JOptionPane.showInputDialog("Tipo de agua (Dulce/Salada):");

            if (id != null && nombre != null) {
                gestor.agregarEntidad(new CentroCultivo(id, nombre, capacidad, agua));
                JOptionPane.showMessageDialog(null, "Centro registrado con éxito.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingrese números válidos en la capacidad.");
        }
    }

    private static void ingresarEmpleado() {
        try {
            String id = JOptionPane.showInputDialog("Ingrese RUT del Empleado:");
            String nombre = JOptionPane.showInputDialog("Nombre del Empleado:");
            String cargo = JOptionPane.showInputDialog("Cargo:");
            double sueldo = Double.parseDouble(JOptionPane.showInputDialog("Sueldo Mensual:"));

            if (id != null && nombre != null) {
                gestor.agregarEntidad(new Empleado(id, nombre, cargo, sueldo));
                JOptionPane.showMessageDialog(null, "Empleado registrado con éxito.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: El sueldo debe ser numérico.");
        }
    }

    private static void mostrarReporte() {
        String reporte = gestor.generarReporteDetallado();
        // Usamos un TextArea dentro del OptionPane para que se vea ordenado si el texto es largo
        javax.swing.JTextArea textArea = new javax.swing.JTextArea(reporte);
        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(textArea);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        scrollPane.setPreferredSize(new java.awt.Dimension(400, 300));

        JOptionPane.showMessageDialog(null, scrollPane, "Reporte General", JOptionPane.PLAIN_MESSAGE);
    }
}