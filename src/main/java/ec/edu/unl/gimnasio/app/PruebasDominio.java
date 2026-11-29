package ec.edu.unl.gimnasio.app;
import ec.edu.unl.gimnasio.modelo.*;
import ec.edu.unl.gimnasio.servicio.Gimnasio;
import ec.edu.unl.gimnasio.excepciones.AccesoDenegadoException;

public class PruebasDominio {
    private static void verificar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
        System.out.println("OK: " + mensaje);
    }
    public static void main(String[] args) throws Exception {
        Gimnasio g = new Gimnasio("Pruebas");
        Main.cargarDatosIniciales(g);
        Socio s = new Socio("1100000003", "Luis", "Pérez", "0993333333", "luis@example.com", TipoEntrenamiento.FUNCIONAL);
        g.registrarSocio(s);
        for (Persona p : g.getPersonas()) System.out.println(p.getNombreCompleto() + " - " + p.getRol());
        verificar(g.getPersonas().size() == 3, "Colección polimórfica sincronizada");
        try { g.registrarSocio(s); throw new AssertionError(); } catch (IllegalArgumentException e) { System.out.println("OK: " + e.getMessage()); }
        Membresia m = s.contratarMembresia(g.getPlanes().get(0), 3);
        verificar(m.calcularPrecio() == 57, "Descuento de tres meses");
        m.registrarPago(57, Pago.EFECTIVO);
        verificar(m.getSaldoPendiente() == 0 && g.calcularIngresos() == 57, "Pago e ingresos correctos");
        try { m.registrarPago(1, Pago.EFECTIVO); throw new AssertionError(); } catch (IllegalArgumentException e) { System.out.println("OK: " + e.getMessage()); }
        try { m.registrarPago(Double.NaN, Pago.EFECTIVO); throw new AssertionError(); } catch (IllegalArgumentException e) { System.out.println("OK: " + e.getMessage()); }
        g.registrarAcceso(s.getCedula()); System.out.println("OK: acceso permitido");
        g.getClases().get(0).inscribirSocio(s);
        verificar(g.getClases().get(0).getInscritos().contains(s), "Inscripción válida");
        m.cambiarEstado(EstadoMembresia.SUSPENDIDA);
        try { g.registrarAcceso(s.getCedula()); throw new AssertionError(); } catch (AccesoDenegadoException e) { System.out.println("OK: acceso denegado: " + e.getMessage()); }
        System.out.println("Todas las pruebas finalizaron correctamente.");
    }
}
