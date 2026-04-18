public class PrincipalLista {
    public static void main(String[] args) {

        ColeccionDatos lista = new ColeccionDatos();

        lista.agregarFinal("Item A");
        lista.agregarFinal("Item B");
        lista.agregarFinal("Item C");
        lista.agregarFinal("Item D");

        lista.mostrar();

        lista.quitarInicio();
        lista.mostrar();

        System.out.println(lista.existe("Item C"));
        System.out.println(lista.obtener(1));

        lista.invertir();
        lista.mostrar();
    }
}