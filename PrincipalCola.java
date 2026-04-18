public class PrincipalCola {
    public static void main(String[] args) {

        EstructuraCola c = new EstructuraCola();

        c.agregar("Usuario 1");
        c.agregar("Usuario 2");
        c.agregar("Usuario 3");

        c.mostrar();

        c.atender();
        c.mostrar();
    }
}