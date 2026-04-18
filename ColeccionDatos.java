import java.util.ArrayList;
import java.util.Collections;

public class ColeccionDatos {

    private ArrayList<String> datos;

    public ColeccionDatos() {
        datos = new ArrayList<>();
    }

    public void agregarInicio(String valor) {
        datos.add(0, valor);
    }

    public void agregarFinal(String valor) {
        datos.add(valor);
    }

    public String quitarInicio() {
        if (datos.isEmpty()) return null;
        return datos.remove(0);
    }

    public boolean existe(String valor) {
        return datos.contains(valor);
    }

    public int total() {
        return datos.size();
    }

    public String obtener(int pos) {
        if (pos < 0 || pos >= datos.size()) return null;
        return datos.get(pos);
    }

    public void eliminar(String valor) {
        datos.remove(valor);
    }

    public void invertir() {
        Collections.reverse(datos);
    }

    public void mostrar() {
        System.out.println(datos);
    }
}