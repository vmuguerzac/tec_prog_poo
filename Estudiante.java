public class Estudiante {
    // Atributos
    private int codigo;
    private String nombre;
    private double nota;

    // variable Static: compartida por todos los objetos
    private static int totalEstudiantes = 0;

    // Constructor
    public Estudiante(){ }

    public Estudiante(int _codigo, String _nombre, double _nota) {
        setCodigo(_codigo);
        setNombre(_nombre);
        setNota(_nota);
        totalEstudiantes++;
    }
    // Getter y Setter
    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        // Validacion
        this.nombre = nombre;
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
         // Validacion
        this.nota = nota;
    }
    // Metodo static
    public static int getTotalEstudiantes(){
        return totalEstudiantes;
    }

    // Metodos
    public void mostrarInfo(){
        System.out.println("Estudiante: " + nombre + " | Nota: " + nota);
    }
}
