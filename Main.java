public class Main {
    public static void main(String[] args) {
        // 4ta versión: Probar en ejecución
        System.out.println("====== INICIO DE PRUEBAS ======\n");
        
        // Instanciar un objeto de tipo Curso
        Curso curso = new Curso("Desarrollo de Aplicaciones Orientadas a Objetos", "INF-200");
        
        // Instanciar 5 objetos de tipo Alumno
        Alumno a1 = new Alumno("Juan", "Pérez", "202301", 20);
        Alumno a2 = new Alumno("María", "Gómez", "202302", 19);
        Alumno a3 = new Alumno("Pedro", "Soto", "202303", 21);
        Alumno a4 = new Alumno("Ana", "López", "202304", 20);
        Alumno a5 = new Alumno("Carlos", "Díaz", "202305", 22);

        // --- PRUEBA: Agregar alumnos ---
        System.out.println(">> Agregando alumnos al curso...");
        curso.agregarAlumno(a1);
        curso.agregarAlumno(a2);
        curso.agregarAlumno(a3);
        curso.agregarAlumno(a4);
        curso.agregarAlumno(a5);

        // --- PRUEBA: Validación al agregar ---
        System.out.println("\n>> Intentando agregar un alumno duplicado (matrícula 202301):");
        curso.agregarAlumno(a1);

        // --- PRUEBA: Mostrar el curso por pantalla (toString modificado) ---
        System.out.println("\n>> Estado actual del curso:");
        System.out.println(curso);

        // --- PRUEBA: Verificar si un alumno pertenece ---
        System.out.println("\n>> Verificando pertenencia de alumnos:");
        String matriculaBuscar = "202303";
        if (curso.perteneceAlCurso(matriculaBuscar)) {
            System.out.println("El alumno con matrícula " + matriculaBuscar + " SÍ pertenece al curso.");
        } else {
            System.out.println("El alumno con matrícula " + matriculaBuscar + " NO pertenece al curso.");
        }
        
        String matriculaInexistente = "209999";
        if (curso.perteneceAlCurso(matriculaInexistente)) {
            System.out.println("El alumno con matrícula " + matriculaInexistente + " SÍ pertenece al curso.");
        } else {
            System.out.println("El alumno con matrícula " + matriculaInexistente + " NO pertenece al curso.");
        }

        // --- PRUEBA: Eliminar alumnos ---
        System.out.println("\n>> Eliminando al alumno con matrícula 202302...");
        curso.eliminarAlumno("202302");
        
        System.out.println("\n>> Intentando eliminar un alumno que no existe (matrícula 999999)...");
        curso.eliminarAlumno("999999");

        // --- PRUEBA: Mostrar estado final ---
        System.out.println("\n>> Estado del curso tras las eliminaciones:");
        System.out.println(curso);
        
        System.out.println("\n====== FIN DE LAS PRUEBAS ======");
    }
}
