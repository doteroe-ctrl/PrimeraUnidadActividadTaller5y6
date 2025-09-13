package Personas;
public class Gerente extends Empleado {
    String departamento;

    public Gerente(String nombre, double salario, String departamento){
        super(nombre, salario);
        this.departamento = departamento;

    }

    @Override
    public void mostrarInformacion(){  //sobrescribimos la salida
        System.out.println("Nombre: "+nombre+", Salario: "+salario+", Departamento: "+departamento);
    }

}
