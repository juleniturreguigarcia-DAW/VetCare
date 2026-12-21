package vetcare.model;

public final class Propietario {
    private final String dni;
    private final String nombre;
    private final String telefono;

    public Propietario(String dni, String nombre, String telefono) {
        this.dni = dni;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }

    @Override
    public String toString() {
        return nombre + " (" + dni + ", " + telefono + ")";
    }
}
