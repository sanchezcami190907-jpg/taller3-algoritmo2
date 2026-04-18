import java.util.LinkedList;
import java.util.Queue;

public class EstructuraCola {

    private Queue<String> cola;

    public EstructuraCola() {
        cola = new LinkedList<>();
    }

    public void agregar(String dato) {
        cola.add(dato);
    }

    public String atender() {
        if (cola.isEmpty()) return null;
        return cola.poll();
    }

    public String primero() {
        if (cola.isEmpty()) return null;
        return cola.peek();
    }

    public void mostrar() {
        System.out.println(cola);
    }
}