import java.util.Locale;

public class MedidorTiempos {

    public int[] generarArregloOrdenado(int tamanio) {
        int[] datos = new int[tamanio];
        for (int i = 0; i < tamanio; i++) {
            datos[i] = i * 2;
        }
        return datos;
    }

    public void ejecutarComparativa(
            int tamanio,
            int objetivo,
            BusquedaLineal lineal,
            BusquedaBinariaIterativa binIter,
            BusquedaBinariaRecursiva binRec) {
        int[] datos = generarArregloOrdenado(tamanio);

        ResultadoBusqueda resLineal = lineal.buscar(datos, objetivo);
        ResultadoBusqueda resBinIter = binIter.buscar(datos, objetivo);
        ResultadoBusqueda resBinRec = binRec.buscar(datos, objetivo);

        imprimirResultado("Lineal", resLineal);
        imprimirResultado("Binaria Iterativa", resBinIter);
        imprimirResultado("Binaria Recursiva", resBinRec);
    }

    public static void imprimirResultado(String nombre, ResultadoBusqueda res) {
        System.out.println(
            nombre
                + " | indice=" + res.getIndice()
                + " | comparaciones=" + res.getComparaciones()
                + " | tiempo=" + String.format(Locale.US, "%.4f ms", res.getTiempoMilis())
        );
    }
}
