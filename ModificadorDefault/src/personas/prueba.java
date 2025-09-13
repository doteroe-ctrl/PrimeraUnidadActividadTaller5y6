package personas;

public class prueba {

    public static void main(String[] args) {
        Persona p = new Persona("Daniel", 19);
        System.out.println("Edad:"+p.edad); //nos deja porque es el mismo paquete

        //System.out.println("Nombre: "p.nombre); //error porque es private

        System.out.println("Nombre: " + p.getNombre());
        p.setNombre("Carlos");
        System.out.println("Nuevo nombre: " + p.getNombre()); //estos son metodos con acceso de paquete por lo que se puede acceder

    }

}
