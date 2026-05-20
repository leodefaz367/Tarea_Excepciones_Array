Este proyecto en Java permite gestionar registros de personas mediante un menú en consola donde se puede registrar, mostrar, actualizar y eliminar estudiantes y docentes
PAra ejemplificar la herencia esta la clase Persona que tiene a sus hijas las clases Estudiante y Docente quienes heredan sus atributos y métodos pero agregando información propia como carrera o asignatura

Se utiliza un ArrayList<Persona> para almacenar dinámicamente los registros de estudiantes y docentes

El sistema implementa operaciones CRUD
-Create: Registrar personas.
-Read: Mostrar registros.
-Update: Actualizar información.
-Delete: Eliminar registros.

Se utiliza try-catch para controlar errores cuando el usuario ingresa datos incorrectos, evitando que el programa termine inesperadamente.
