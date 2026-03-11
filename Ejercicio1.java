public class Ejercicio1 {
    public static void main(String[] args) {
        // rango hilos
        long[][] rangos = {
                { 1, 250000 },
                { 250001, 500000 },
                { 500001, 750000 },
                { 750001, 1000000 }
        };

        Thread[] hilos = new Thread[4]; // arreglo hilos, en el cual guarda los hilos en ejecucion
        Sumador[] sumadores = new Sumador[4]; // arreglo sumador, en el cual guarda los sumadores

        System.out.println("Iniciando cálculo con múltiples hilos...");

        // Crear e iniciar los hilos
        for (int i = 0; i < 4; i++) {
            sumadores[i] = new Sumador(rangos[i][0], rangos[i][1], i + 1);
            hilos[i] = new Thread(sumadores[i]);
            hilos[i].start();
        }

        long sumaTotal = 0;

        // Esperar a que todos los hilos finalicen (usando join)
        for (int i = 0; i < 4; i++) {
            try {
                hilos[i].join(); // Espera a que termine este hilo
                sumaTotal += sumadores[i].getSumaParcial();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Mostrar la suma total en consola
        System.out.println("\nLa suma total de 1 a 1,000,000 es: " + sumaTotal);
    }
}

// Implementación de Runnable para calcular la suma en una parte del rango
class Sumador implements Runnable {
    private long inicio;
    private long fin;
    private int idHilo;
    private long sumaParcial;

    public Sumador(long inicio, long fin, int idHilo) {
        this.inicio = inicio;
        this.fin = fin;
        this.idHilo = idHilo;
        this.sumaParcial = 0;
    }

    @Override
    public void run() {
        System.out.println("Hilo " + idHilo + " calculando suma del " + inicio + " al " + fin);
        for (long i = inicio; i <= fin; i++) {
            sumaParcial += i;
        }
        System.out.println("Hilo " + idHilo + " finalizó. Suma parcial: " + sumaParcial);
    }

    public long getSumaParcial() {
        return sumaParcial;
    }
}
