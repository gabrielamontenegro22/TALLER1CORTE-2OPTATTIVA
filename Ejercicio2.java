public class Ejercicio2 {
    public static void main(String[] args) {
        // La cuenta debe iniciar con un saldo de 1000
        CuentaBancaria cuenta = new CuentaBancaria(1000);
        
        System.out.println("Saldo inicial de la cuenta: " + cuenta.getSaldo() + "\n");

        // Crear 3 hilos que representen clientes
        Thread cliente1 = new Thread(new Cliente(cuenta, "Cliente 1"));
        Thread cliente2 = new Thread(new Cliente(cuenta, "Cliente 2"));
        Thread cliente3 = new Thread(new Cliente(cuenta, "Cliente 3"));

        // Iniciar los hilos (simulando retiros concurrentes)
        cliente1.start();
        cliente2.start();
        cliente3.start();

        // Esperar a que todos finalicen para mostrar el saldo final
        try {
            cliente1.join();
            cliente2.join();
            cliente3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nTodos los clientes han terminado.");
        System.out.println("Saldo final de la cuenta: " + cuenta.getSaldo());
    }
}

class CuentaBancaria {
    private int saldo;

    public CuentaBancaria(int saldoInicial) {
        this.saldo = saldoInicial;
    }

    // Método sincronizado para evitar problemas de concurrencia y carrera de datos.
    // Garantiza que solo un hilo evalúe el saldo y retire a la vez.
    public synchronized void retirar(int cantidad, String nombreCliente) {
        System.out.println(nombreCliente + " intenta retirar " + cantidad + " (Saldo actual: " + saldo + ")");
        
        // Se evita que el saldo quede negativo
        if (saldo >= cantidad) {
            System.out.println("  -> " + nombreCliente + " verifica que hay saldo suficiente. Procesando...");
            
            // Se simula un tiempo de procesamiento para forzar una condición de carrera si no estuviera protegido
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            saldo -= cantidad;
            System.out.println("  -> " + nombreCliente + " retiró exitosamente. Nuevo saldo: " + saldo + "\n");
        } else {
            System.out.println("  -> " + nombreCliente + " no pudo retirar. ¡Saldo insuficiente!\n");
        }
    }

    public int getSaldo() {
        return saldo;
    }
}

class Cliente implements Runnable {
    private CuentaBancaria cuenta;
    private String nombre;

    public Cliente(CuentaBancaria cuenta, String nombre) {
        this.cuenta = cuenta;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        // Cada cliente intentará retirar 400
        cuenta.retirar(400, nombre);
    }
}
