package gestion.universidad;

import java.util.HashSet;
import java.util.Set;

/**
 * Representa a un Profesor, que es un tipo de Persona.
 */
public class Profesor extends Persona {

    private String departamento;
    private Set<String> asignaturas;

    public Profesor(int dni, String nombre, String apellido, FechaNacimiento fechaNacimiento, String departamento) {
        super(dni, nombre, apellido, fechaNacimiento);
        this.departamento = departamento;
        this.asignaturas = new HashSet<>();
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    // Método para agregar una asignatura (sin duplicados)
    public void agregarAsignatura(String asignatura) {
        asignaturas.add(asignatura);
    }

    public Set<String> getAsignaturas() {
        return asignaturas;
    }

    @Override
    public String getRol() {
        return "Profesor";
    }
}
