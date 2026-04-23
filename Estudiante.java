public class Estudiante {
    // Atributos
    private int codigo;
    private String nombre;
    private double nota;

    // Constructor
    public Estudiante(){ }

    public Estudiante(int _codigo, String _nombre, double _nota) {
        setCodigo(_codigo);
        setNombre(_nombre);
        setNota(_nota);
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

    // Metodos
    public void mostrarInfo(){
        System.out.println("Estudiante: " + nombre + " | Nota: " + nota);
    }
}
