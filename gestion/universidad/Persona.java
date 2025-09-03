package gestion.universidad;

/**
 * Clase abstracta que representa una persona en la universidad.
 */
public abstract class Persona {
    protected int dni;
    protected String nombre;
    protected String apellido;
    protected FechaNacimiento fechaNacimiento;

    // Constructor con DNI explícito
    public Persona(int dni, String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
    }

    // Constructor sin DNI: genera uno único
    public Persona(String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        this.dni = GeneradorDNI.generarDNI();
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public FechaNacimiento getFechaNacimiento() { return fechaNacimiento; }

    public abstract String getRol();

    @Override
    public String toString() {
        return "DNI: " + dni +
               ", Nombre: " + nombre + " " + apellido +
               ", Rol: " + getRol() +
               ", Fecha de Nacimiento: " + fechaNacimiento;
    }
}