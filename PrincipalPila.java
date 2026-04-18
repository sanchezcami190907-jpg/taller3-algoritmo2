public class PrincipalPila {
    public static void main(String[] args) {

        EstructuraPila p = new EstructuraPila();

        p.insertar("A");
        p.insertar("B");
        p.insertar("C");

        p.mostrar();

        p.retirar();
        p.mostrar();
    }
}