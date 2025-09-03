package gestion.universidad;

/**
 * Representa a un Administrativo, que es un tipo de Persona.
 */
public class Administrativo extends Persona {
    // Constructor: genera automáticamente el DNI único
    public Administrativo(String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        super(nombre, apellido, fechaNacimiento);
    }

    // Constructor alternativo: asignar un DNI específico
    public Administrativo(int dni, String nombre, String apellido, FechaNacimiento fechaNacimiento) {
        super(dni, nombre, apellido, fechaNacimiento);
    }

    @Override
    public String getRol() {
        return "Administrativo";
    }
}