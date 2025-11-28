package herenciapoo;

public class Alumno extends Persona {
    private String grupo;

    public Alumno(String nombre, String apellidos, int anyoNacimiento) {
        super(nombre, apellidos, anyoNacimiento);
        this.grupo = "No asignado";
    }

    public void ponGrupo(String g, char c) {
        this.grupo = g + c;
    }

    @Override
    public String toString() {
        return super.toString() + " | Grupo: " + grupo;
    }
}
