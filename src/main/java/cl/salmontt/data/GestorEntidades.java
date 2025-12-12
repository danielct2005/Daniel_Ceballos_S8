package cl.salmontt.data;

import cl.salmontt.model.Registrable;
import cl.salmontt.model.Empleado;
import cl.salmontt.model.CentroCultivo;
import java.util.ArrayList;

public class GestorEntidades {
    // Colección polimórfica: Acepta cualquier cosa que sea 'Registrable'
    private ArrayList<Registrable> listaEntidades = new ArrayList<>();

    public void agregarEntidad(Registrable entidad) {
        listaEntidades.add(entidad);
    }

    public ArrayList<Registrable> obtenerTodas() {
        return listaEntidades;
    }

    // Método para generar el reporte usando instanceof
    public String generarReporteDetallado() {
        StringBuilder reporte = new StringBuilder();

        if (listaEntidades.isEmpty()) {
            return "No hay registros en el sistema.";
        }

        for (Registrable r : listaEntidades) {
            reporte.append(r.mostrarResumen()).append("\n");

            // Lógica diferenciada con INSTANCEOF
            if (r instanceof Empleado) {
                Empleado emp = (Empleado) r; // Casting
                reporte.append("   [INFO INTERNA]: ").append(emp.obtenerBeneficio()).append("\n");
            } else if (r instanceof CentroCultivo) {
                reporte.append("   [ESTADO]: Operativo y monitoreado.\n");
            }

            reporte.append("-----------------------------\n");
        }
        return reporte.toString();
    }
}