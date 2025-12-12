package cl.salmontt.model;

public class CentroCultivo extends Entidad {
    private int capacidadToneladas;
    private String tipoAgua; // "Dulce" o "Salada"

    public CentroCultivo(String id, String nombre, int capacidadToneladas, String tipoAgua) {
        super(id, nombre); // Llamada al constructor padre
        this.capacidadToneladas = capacidadToneladas;
        this.tipoAgua = tipoAgua;
    }

    @Override
    public String mostrarResumen() {
        return "🐟 CENTRO: " + nombre + " (" + id + ")\n" +
                "   - Capacidad: " + capacidadToneladas + " ton\n" +
                "   - Tipo de Agua: " + tipoAgua;
    }
}