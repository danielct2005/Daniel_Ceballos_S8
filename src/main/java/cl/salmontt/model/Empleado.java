package cl.salmontt.model;

public class Empleado extends Entidad {
    private String cargo;
    private double sueldo;

    public Empleado(String id, String nombre, String cargo, double sueldo) {
        super(id, nombre);
        this.cargo = cargo;
        this.sueldo = sueldo;
    }

    @Override
    public String mostrarResumen() {
        return "👷 EMPLEADO: " + nombre + " (" + id + ")\n" +
                "   - Cargo: " + cargo + "\n" +
                "   - Sueldo: $" + sueldo;
    }

    // Método específico para probar instanceof luego
    public String obtenerBeneficio() {
        return "Bono de producción activo.";
    }
}