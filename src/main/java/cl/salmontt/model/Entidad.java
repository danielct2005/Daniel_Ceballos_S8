package cl.salmontt.model;

public abstract class Entidad implements Registrable {
    protected String id;
    protected String nombre;

    public Entidad(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // Getters comunes
    public String getNombre() { return nombre; }
}