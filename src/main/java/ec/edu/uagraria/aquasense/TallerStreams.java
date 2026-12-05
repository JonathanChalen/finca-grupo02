package ec.edu.uagraria.aquasense;

import java.util.*;
import java.util.stream.*;

public class TallerStreams {

    public static void main(String[] args) {

        // Obtener los datos de las cosechas.
        List<Cosecha> cosechas = DatosCosechas.obtener();

        // Agrupar las cosechas por provincia y sumar los kilogramos.
        cosechas.stream()
                .collect(Collectors.groupingBy(
                        Cosecha::provincia,
                        Collectors.summingDouble(Cosecha::kg)
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e -> System.out.println(e.getKey() + " -> " + e.getValue() + " kg"));
    }
}
