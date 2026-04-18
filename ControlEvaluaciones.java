public class ControlEvaluaciones {

    private double[] notas;
    private int cantidad;

    public ControlEvaluaciones(int capacidad) {
        notas = new double[capacidad];
        cantidad = 0;
    }

    public void agregarNota(double valor) {
        notas[cantidad++] = valor;
    }

    public void ordenar() {
        for (int i = 0; i < cantidad - 1; i++) {
            for (int j = 0; j < cantidad - i - 1; j++) {
                if (notas[j] > notas[j + 1]) {
                    double aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }
    }

    public double promedio() {
        double suma = 0;
        for (int i = 0; i < cantidad; i++) {
            suma += notas[i];
        }
        return suma / cantidad;
    }

    public double maximo() {
        double mayor = notas[0];
        for (int i = 1; i < cantidad; i++) {
            if (notas[i] > mayor) mayor = notas[i];
        }
        return mayor;
    }

    public double minimo() {
        double menor = notas[0];
        for (int i = 1; i < cantidad; i++) {
            if (notas[i] < menor) menor = notas[i];
        }
        return menor;
    }

    public int aprobados(double limite) {
        int cont = 0;
        for (int i = 0; i < cantidad; i++) {
            if (notas[i] >= limite) cont++;
        }
        return cont;
    }
}