public class Docente extends Persona {
    private String asignatura;

    public Docente(String cedula, String nombre, int edad, String asignatura) {
        super(cedula, nombre, edad);
        this.asignatura = asignatura;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Tipo: Docente");
        System.out.println("Cedula: " + cedula);
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Asignatura: " + asignatura);
    }
}