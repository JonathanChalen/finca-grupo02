package ec.edu.uagraria.aquasense;

// Clase que representa un sensor y permite ejecutarlo en un hilo.
public class Sensor implements Runnable {

    // Nombre del sensor.
    private final String nombre;

    // Unidad de medida.
    private final String unidad;

    // Lecturas que realizará el sensor.
    private final double[] lecturas;

    // Promedio calculado al finalizar.
    private double promedio;

    // Constructor del sensor.
    public Sensor(String nombre, String unidad, double... lecturas) {
        this.nombre = nombre;
        this.unidad = unidad;
        this.lecturas = lecturas;
    }

    // Método que ejecutará el hilo.
    @Override
    public void run() {

        // Variable para acumular las lecturas.
        double suma = 0;

        // Recorrer todas las lecturas.
        for (double valor : lecturas) {

            // Sumar el valor actual.
            suma += valor;

            // Mostrar el nombre del hilo y la lectura.
            System.out.println("[" + Thread.currentThread().getName() + "] "
                    + nombre + ": " + valor + " " + unidad);

            // Pausar el hilo durante 500 milisegundos.
            try {
                Thread.sleep(500);

            } catch (InterruptedException e) {

                // Restaurar la interrupción.
                Thread.currentThread().interrupt();

                // Terminar la ejecución.
                return;
            }
        }

        // Calcular el promedio.
        promedio = suma / lecturas.length;
    }

    // Obtener el nombre.
    public String getNombre() {
        return nombre;
    }

    // Obtener la unidad.
    public String getUnidad() {
        return unidad;
    }

    // Obtener el promedio.
    public double getPromedio() {
        return promedio;
    }
}
