package App;

//SE IMPORTA LAS CLASES DE DIRECCION Y EMPLEADO
import Model.Direccion;
import Model.Empleado;


public class Main {
    public static void main(String[] args) {
        //SE CREA LAS INSTANCIAS DE LOS OBJETOS

        //EMPLEADO 1
        Direccion direccion1 = new Direccion("de los Lagos", "Puerto Montt", "Calbuco",
                "Avenida Jose Manuel Balmaceda", 283);

        Empleado empleado1 = new Empleado("Rodrigo", "Flores", direccion1, "TI"
                , "Network Engineer");
        //EMPLEADO 2
        Direccion direccion2 = new Direccion("Metropolitana", "Santiago", "Providencia",
                "Antonio Varas", 666);
        Empleado empleado2 = new Empleado("Ivan", "Elizondo", direccion2, "TI",
                "Software Engineer");

        System.out.println(empleado1);
        System.out.println("***************************************");
        System.out.println(empleado2);

    }
}
