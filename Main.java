import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Persona> personas = new ArrayList<>();

    public static void main(String[] args) {
        int opcion = 0;

        do {
            try {
                System.out.println("=========MENU=========");
                System.out.println("1. Registrar persona");
                System.out.println("2. Mostrar registros");
                System.out.println("3. Actualizar registro");
                System.out.println("4. Eliminar registro");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opcion: ");

                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1:
                        registrarPersona();
                        break;
                    case 2:
                        mostrarRegistros();
                        break;
                    case 3:
                        actualizarRegistro();
                        break;
                    case 4:
                        eliminarRegistro();
                        break;
                    case 5:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción inválida intente nuevamente");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar solo numeros.");
            }

        } while (opcion != 5);
    }

    public static void registrarPersona() {
        try {
            System.out.println("1. Estudiante");
            System.out.println("2. Docente");
            System.out.print("Seleccione tipo: ");
            int tipo = Integer.parseInt(sc.nextLine());

            System.out.print("Ingrese cedula: ");
            String cedula = sc.nextLine();

            if (cedula.isEmpty()) {
                System.out.println("Campo obligatorio.");
                return;
            }

            for (Persona p : personas) {
                if (p.getCedula().equals(cedula)) {
                    System.out.println("La cedula ya existe.");
                    return;
                }
            }

            System.out.print("Ingrese nombre: ");
            String nombre = sc.nextLine();

            if (nombre.isEmpty()) {
                System.out.println("Campo obligatorio.");
                return;
            }

            System.out.print("Ingrese edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            if (tipo == 1) {
                System.out.print("Ingrese carrera: ");
                String carrera = sc.nextLine();

                if (carrera.isEmpty()) {
                    System.out.println("Campo obligatorio.");
                    return;
                }

                personas.add(new Estudiante(cedula, nombre, edad, carrera));
                System.out.println("Registro agregado correctamente.");

            } else if (tipo == 2) {
                System.out.print("Ingrese asignatura: ");
                String asignatura = sc.nextLine();

                if (asignatura.isEmpty()) {
                    System.out.println("Campo obligatorio.");
                    return;
                }

                personas.add(new Docente(cedula, nombre, edad, asignatura));
                System.out.println("Registro agregado correctamente.");

            } else {
                System.out.println("Error: opcion invalida. Intente nuevamente.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar solo numeros.");
        }
    }

    public static void mostrarRegistros() {
        if (personas.isEmpty()) {
            System.out.println("No existen registros.");
            return;
        }

        int estudiantes = 0;
        int docentes = 0;

        for (int i = 0; i < personas.size(); i++) {
            System.out.println("\nRegistro " + i);

            personas.get(i).mostrarDatos();

            if (personas.get(i) instanceof Estudiante) {
                estudiantes++;
            } else if (personas.get(i) instanceof Docente) {
                docentes++;
            }
        }

        System.out.println("\nTotal estudiantes: " + estudiantes);
        System.out.println("Total docentes: " + docentes);
    }

    public static void actualizarRegistro() {
        try {
            System.out.print("Ingrese posicion del registro: ");
            int posicion = Integer.parseInt(sc.nextLine());

            if (posicion < 0 || posicion >= personas.size()) {
                System.out.println("Registro no encontrado.");
                return;
            }

            Persona persona = personas.get(posicion);

            System.out.print("Nuevo nombre: ");
            String nombre = sc.nextLine();

            if (nombre.isEmpty()) {
                System.out.println("Campo obligatorio.");
                return;
            }

            System.out.print("Nueva edad: ");
            int edad = Integer.parseInt(sc.nextLine());

            persona.setNombre(nombre);
            persona.setEdad(edad);

            if (persona instanceof Estudiante) {
                System.out.print("Nueva carrera: ");
                String carrera = sc.nextLine();

                if (carrera.isEmpty()) {
                    System.out.println("Campo obligatorio.");
                    return;
                }

                ((Estudiante) persona).setCarrera(carrera);

            } else if (persona instanceof Docente) {
                System.out.print("Nueva asignatura: ");
                String asignatura = sc.nextLine();

                if (asignatura.isEmpty()) {
                    System.out.println("Campo obligatorio.");
                    return;
                }

                ((Docente) persona).setAsignatura(asignatura);
            }

            personas.set(posicion, persona);

            System.out.println("Registro actualizado correctamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar solo numeros.");
        }
    }

    public static void eliminarRegistro() {
        try {
            System.out.print("Ingrese posicion del registro: ");
            int posicion = Integer.parseInt(sc.nextLine());

            if (posicion < 0 || posicion >= personas.size()) {
                System.out.println("Registro no encontrado.");
                return;
            }

            System.out.print("Desea eliminar el registro? s/n: ");
            String respuesta = sc.nextLine();

            if (respuesta.equalsIgnoreCase("s")) {
                personas.remove(posicion);
                System.out.println("Registro eliminado correctamente.");
            } else {
                System.out.println("Eliminacion cancelada.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar solo numeros.");
        }
    }
}