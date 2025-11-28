package herenciapoo;

public class Main {
    public static void main(String[] args) {

        Persona p1 = new Persona("Luisa", "Asenjo", 1978);
        p1.setAnyoNacimiento(1990);
        System.out.println("P1: " + p1);

        Alumno a1 = new Alumno("Juan", "Ugarte", 1985);
        a1.ponGrupo("66", 'M');
        System.out.println("A1: " + a1);

        Profesor prof1 = new Profesor("Roberto", "Herrera", 1975);
        prof1.setSalarioBase(4200.00);
        prof1.setEspecialidad("Programación Orientada a Objetos");
        System.out.println("Prof1: " + prof1);
        
        System.out.println("\n--- Prueba de error ---");
        prof1.setSalarioBase(500.00); 
    }
}
