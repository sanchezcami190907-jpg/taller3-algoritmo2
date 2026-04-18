import java.util.Stack;

public class EstructuraPila {

    private Stack<String> pila;

    public EstructuraPila() {
        pila = new Stack<>();
    }

    public void insertar(String dato) {
        pila.push(dato);
    }

    public String retirar() {
        if (pila.isEmpty()) return null;
        return pila.pop();
    }

    public String verTope() {
        if (pila.isEmpty()) return null;
        return pila.peek();
    }

    public void mostrar() {
        System.out.println(pila);
    }
}