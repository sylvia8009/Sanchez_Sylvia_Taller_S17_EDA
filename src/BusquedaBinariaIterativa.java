public class BusquedaBinariaIterativa {

    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long inicioTiempo = System.nanoTime();

        if (datos == null || datos.length == 0) {
            long finTiempo = System.nanoTime();
            return new ResultadoBusqueda(-1, 0, finTiempo - inicioTiempo);
        }

        int inicio = 0;
        int fin = datos.length - 1;
        int comparaciones = 0;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2;
            comparaciones++;

            if (datos[medio] == objetivo) {
                long finTiempo = System.nanoTime();
                return new ResultadoBusqueda(medio, comparaciones, finTiempo - inicioTiempo);
            } else if (datos[medio] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        long finTiempo = System.nanoTime();
        return new ResultadoBusqueda(-1, comparaciones, finTiempo - inicioTiempo);
    }
}
