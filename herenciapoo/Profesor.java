package herenciapoo;

public class Profesor extends Persona {

    private double salarioBase;
    private String especialidad;

    public Profesor(String nombre, String apellidos, int anyoNacimiento) {
        super(nombre, apellidos, anyoNacimiento);
        this.especialidad = "Sin asignar";
    }

    public void setSalarioBase(double salario) {
        if (salario < 1000) {
            System.out.println("Error: El salario no puede ser menor a 1000. Valor introducido: " + salario);
        } else {
            this.salarioBase = salario;
        }
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setEspecialidad(String esp) {
        this.especialidad = esp;
    }

    @Override
    public String toString() {
        return super.toString() + 
         " | Salario: " + salarioBase + 
         " | Especialidad: " + especialidad;
    }
}
