package ec.edu.unl.gimnasio.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Socio extends Persona {

    private static int totalSocios = 0;

    private String correo;
    private TipoEntrenamiento tipoEntrenamiento;
    private final LocalDate fechaRegistro;
    private final List<Membresia> membresias;

    public Socio(String cedula, String nombre, String apellido, String telefono, String correo, TipoEntrenamiento tipoEntrenamiento) {
        super(cedula, nombre, apellido, telefono);
        setCorreo(correo);
        setTipoEntrenamiento(tipoEntrenamiento);
        this.fechaRegistro = LocalDate.now();
        this.membresias = new ArrayList<>();
        totalSocios++;
    }

    public TipoEntrenamiento getTipoEntrenamiento() { return tipoEntrenamiento; }

    public final void setTipoEntrenamiento(TipoEntrenamiento tipo) {
        if (tipo == null) throw new IllegalArgumentException("El tipo de entrenamiento es obligatorio.");
        this.tipoEntrenamiento = tipo;
    }

    @Override
    public String getRol() {
        return "Socio";
    }

    /**
     * Contrata una membresía que empieza hoy.
     */
    public Membresia contratarMembresia(Plan plan, int meses) {
        return contratarMembresia(plan, meses, LocalDate.now());
    }

    /**
     * Crea la membresía (el socio controla su ciclo de vida). No se permite
     * contratar una nueva si el socio ya tiene una membresía vigente o suspendida.
     */
    public Membresia contratarMembresia(Plan plan, int meses, LocalDate fechaInicio) {
        if (membresias.stream().anyMatch(m -> m.estaVigente() || m.getEstado() == EstadoMembresia.SUSPENDIDA)) {
            throw new IllegalStateException("El socio ya tiene una membresía vigente o suspendida.");
        }
        Membresia membresia = new Membresia(plan, meses, fechaInicio);
        membresias.add(membresia);
        return membresia;
    }

    public boolean tieneMembresiaVigente() {
        for (Membresia membresia : membresias) {
            if (membresia.estaVigente()) {
                return true;
            }
        }
        return false;
    }

    public Membresia getMembresiaActual() {
        if (membresias.isEmpty()) {
            throw new IllegalStateException("El socio " + getCedula() + " no tiene membresías.");
        }
        return membresias.get(membresias.size() - 1);
    }

    public static int getTotalSocios() {
        return totalSocios;
    }

    public String getCorreo() {
        return correo;
    }

    public final void setCorreo(String correo) {
        if (correo == null || !correo.trim().matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+")) {
            throw new IllegalArgumentException("El correo no es válido (ejemplo: nombre@correo.com).");
        }
        this.correo = correo.trim();
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    /**
     * Lista de solo lectura: las membresías solo se agregan con contratarMembresia().
     */
    public List<Membresia> getMembresias() {
        return Collections.unmodifiableList(membresias);
    }

    @Override
    public String toString() {
        return super.toString() + " | " + tipoEntrenamiento + " | " + correo + " | registro: " + fechaRegistro;
    }
}
