package herenciapoo;

public class Persona {
    private String nombre;
    private String apellidos;
    private int anyoNacimiento;

    public Persona(String nombre, String apellidos, int anyoNacimiento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.anyoNacimiento = anyoNacimiento;
    }

    public void setAnyoNacimiento(int anyo) {
        this.anyoNacimiento = anyo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public int getAnyoNacimiento() {
        return anyoNacimiento;
    }

    @Override
    public String toString() {
        return nombre + " " + apellidos + " (" + anyoNacimiento + ")";
    }
}
