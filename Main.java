public class Main {
    public static void main(String[] args){
        Estudiante e1 = new Estudiante(1001, "Ana García", 16.5);
        Estudiante e2 = new Estudiante(1002, "Lios Torres", 14.0);
        Estudiante e3 = new Estudiante(1003, "Rosa Díaz", 18.0);

        e1.mostrarInfo();
        e2.mostrarInfo();
        e3.mostrarInfo();

        System.out.println("Total Estudiantes: " + Estudiante.getTotalEstudiantes());
    }
    
}
