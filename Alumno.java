public class Alumno {
    // Atributos privados para garantizar el encapsulamiento
    private String nombre;
    private String apellido;
    private String matricula; // Identificador único
    private int edad;

    // Constructor sin parámetros
    public Alumno() {
        this.nombre = "";
        this.apellido = "";
        this.matricula = "";
        this.edad = 0;
    }

    // Constructor con parámetros
    public Alumno(String nombre, String apellido, String matricula, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.matricula = matricula;
        this.edad = edad;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getMatricula() { return matricula; }
    // ¿Todos los atributos deben tener un setter asociado?
    // Depende del contexto de negocio. Un atributo como "matricula" idealmente no 
    // debería cambiar una vez asignado (se podría quitar el setter y hacerlo inmutable).
    // Para efectos de este ejercicio los dejaremos definidos.
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    // Modificación del método toString()
    @Override
    public String toString() {
        return "Alumno [Matrícula=" + matricula + ", Nombre=" + nombre + " " + apellido + ", Edad=" + edad + "]";
    }
}
