import Personas.Empleado;
import Personas.Gerente;
import Vehiculos.Moto;

public class Prueba {
    public static void main(String[] args) {
        Empleado a = new Empleado("Rafael", 1400000);
        Gerente b = new Gerente("Diego", 5000000, "Marketing");

        System.out.println("Empleado: ");
        a.mostrarInformacion();
        
        System.out.println("Gerente: ");
        b.mostrarInformacion();

        Moto m1 = new Moto("Deportiva", "Yamaha", 600);
       // System.out.println(m1.tipo);
       // System.out.println(m1.marca); //no se puede acceder porque los atributos estan en una clase no relacionada

    }

}
