public class BusquedaLineal {

    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long inicioTiempo = System.nanoTime();

        if (datos == null || datos.length == 0) {
            long finTiempo = System.nanoTime();
            return new ResultadoBusqueda(-1, 0, finTiempo - inicioTiempo);
        }

        int comparaciones = 0;

        for (int i = 0; i < datos.length; i++) {
            comparaciones++;
            if (datos[i] == objetivo) {
                long finTiempo = System.nanoTime();
                return new ResultadoBusqueda(i, comparaciones, finTiempo - inicioTiempo);
            }
        }

        long finTiempo = System.nanoTime();
        return new ResultadoBusqueda(-1, comparaciones, finTiempo - inicioTiempo);
    }
}
