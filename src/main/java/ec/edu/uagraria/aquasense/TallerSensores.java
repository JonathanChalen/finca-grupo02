package ec.edu.uagraria.aquasense;

// Clase principal del taller de sensores.
public class TallerSensores {

    // Método principal del programa.
    public static void main(String[] args) throws InterruptedException {

        // Crear el sensor de humedad con cuatro lecturas.
        Sensor humedad = new Sensor("Humedad", "%", 64, 60, 57, 55);

        // Crear el sensor de temperatura con cuatro lecturas.
        Sensor temperatura = new Sensor("Temperatura", "°C", 26, 28, 30, 32);

        // Registrar el tiempo inicial.
        long inicio = System.currentTimeMillis();

        // Crear un hilo para cada sensor.
        Thread hiloHumedad = new Thread(humedad, "Hilo-Humedad");
        Thread hiloTemperatura = new Thread(temperatura, "Hilo-Temperatura");

        // Iniciar los dos hilos.
        hiloHumedad.start();
        hiloTemperatura.start();

        // Esperar a que los dos hilos terminen.
        hiloHumedad.join();
        hiloTemperatura.join();

        // Calcular el tiempo total.
        long tiempo = System.currentTimeMillis() - inicio;

        // Mostrar el promedio de humedad.
        System.out.println("Promedio humedad: " + humedad.getPromedio() + " %");

        // Mostrar el promedio de temperatura.
        System.out.println("Promedio temperatura: "
                + temperatura.getPromedio() + " °C");

        // Mostrar el tiempo de ejecución.
        System.out.println("Tiempo total: " + tiempo + " ms");
    }
}
