package ec.edu.uagraria.aquasense;

/**
 * Representa una cosecha de una finca ecuatoriana.
 */
public record Cosecha(
        String finca,
        String cultivo,
        String provincia,
        double kg,
        double precioKg
) {

    // Calcula el ingreso bruto de la cosecha.
    public double ingreso() {
        return kg * precioKg;
    }
}
