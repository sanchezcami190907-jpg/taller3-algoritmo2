public class PrincipalArray {
    public static void main(String[] args) {

        ControlEvaluaciones c = new ControlEvaluaciones(10);

        double[] datos = {3.2, 4.5, 2.7, 5.0, 3.1, 1.8, 4.0, 3.9, 2.5, 4.8};

        for (double d : datos) {
            c.agregarNota(d);
        }

        c.ordenar();

        System.out.println("Promedio: " + c.promedio());
        System.out.println("Mayor: " + c.maximo());
        System.out.println("Menor: " + c.minimo());
        System.out.println("Aprobados: " + c.aprobados(3.0));
    }
}