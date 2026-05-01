import java.util.ArrayList;

public class Curso {
    private String nombre;
    private String codigo;
    private ArrayList<Alumno> alumnos;

    // Constructor sin parámetros
    public Curso() {
        this.nombre = "";
        this.codigo = "";
        this.alumnos = new ArrayList<>();
    }

    // Constructor con parámetros
    public Curso(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.alumnos = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }

    // Método para agregar alumnos con validación de no duplicidad por matrícula
    public boolean agregarAlumno(Alumno nuevoAlumno) {
        if (nuevoAlumno == null)
            return false;

        // Validación: verificar si ya existe el alumno
        if (perteneceAlCurso(nuevoAlumno.getMatricula())) {
            System.out
                    .println("Error: El alumno con matrícula " + nuevoAlumno.getMatricula() + " ya está en el curso.");
            return false;
        }

        alumnos.add(nuevoAlumno);
        return true;
    }

    // Método para eliminar alumno por matrícula
    public boolean eliminarAlumno(String matricula) {
        for (int i = 0; i < alumnos.size(); i++) {
            if (alumnos.get(i).getMatricula().equals(matricula)) {
                alumnos.remove(i);
                return true;
            }
        }
        System.out.println("Error: No se encontró alumno con matrícula " + matricula + " para eliminar.");
        return false;
    }

    // Método para saber si un alumno pertenece al curso, buscando por su matrícula
    public boolean perteneceAlCurso(String matricula) {
        for (Alumno a : alumnos) {
            if (a.getMatricula().equals(matricula)) {
                return true;
            }
        }
        return false;
    }

    // Modificación del método toString para mostrar todo el curso
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Curso: ").append(nombre).append(" (Código: ").append(codigo).append(")\n");
        sb.append("Cantidad de alumnos: ").append(alumnos.size()).append("\n");
        sb.append("Listado de alumnos inscritos:\n");

        if (alumnos.isEmpty()) {
            sb.append("  - No hay alumnos inscritos.\n");
        } else {
            for (Alumno a : alumnos) {
                sb.append("  - ").append(a.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}
