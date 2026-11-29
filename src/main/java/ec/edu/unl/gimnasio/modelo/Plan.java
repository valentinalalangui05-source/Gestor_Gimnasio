package ec.edu.unl.gimnasio.modelo;

/**
 * Plan de membresía del gimnasio (Estudiantil o Normal).
 */
public class Plan {


    private final TipoPlan tipo;
    private double precioMensual;

    public Plan(TipoPlan tipo, double precioMensual) {
        this.tipo = validarTipo(tipo);
        setPrecioMensual(precioMensual);
    }

    private static TipoPlan validarTipo(TipoPlan tipo) {
        if (tipo == null) throw new IllegalArgumentException("El tipo de plan es obligatorio.");
        return tipo;
    }

    public TipoPlan getTipo() {
        return tipo;
    }

    public double getPrecioMensual() {
        return precioMensual;
    }

    public final void setPrecioMensual(double precioMensual) {
        if (!Double.isFinite(precioMensual) || precioMensual <= 0) {
            throw new IllegalArgumentException("El precio mensual debe ser mayor que cero.");
        }
        this.precioMensual = precioMensual;
    }

    @Override
    public String toString() {
        return "Plan " + tipo + " - $" + String.format("%.2f", precioMensual) + " mensual";
    }
}
