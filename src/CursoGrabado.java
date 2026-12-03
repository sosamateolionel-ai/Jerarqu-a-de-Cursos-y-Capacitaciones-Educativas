import java.time.LocalDate;

public class CursoGrabado extends Curso {
    private static final double VELOCIDAD_MINIMA_MBPS = 2.0;   // para reproducir video
    private static final double DESCUENTO_AUTOGUIADO = 0.10;   // sin tutoría ni cupo

    private String plataforma;
    private LocalDate fechaLimiteAcceso;

    public CursoGrabado(String nombreCurso, int horasTotales, double precioBase,
                        String plataforma, LocalDate fechaLimiteAcceso) {
        super(nombreCurso, horasTotales, precioBase);
        this.plataforma = plataforma;
        this.fechaLimiteAcceso = fechaLimiteAcceso;
    }

    public String getPlataforma() { return plataforma; }
    public LocalDate getFechaLimiteAcceso() { return fechaLimiteAcceso; }

    @Override
    public String getTipo() { return "CURSO GRABADO"; }

    // Suma un descuento propio al de carga horaria
    @Override
    protected double getPorcentajeDescuento() {
        return super.getPorcentajeDescuento() + DESCUENTO_AUTOGUIADO;
    }

    // Valida la vigencia del acceso y la conectividad del alumno
    @Override
    public boolean inscribir(Alumno alumno, LocalDate fechaInscripcion) {
        if (fechaInscripcion.isAfter(fechaLimiteAcceso)) {
            return rechazar(alumno, "el acceso venció el " + formatearFecha(fechaLimiteAcceso) + ".");
        }
        if (alumno.getVelocidadInternetMbps() < VELOCIDAD_MINIMA_MBPS) {
            return rechazarPorConexion(alumno, VELOCIDAD_MINIMA_MBPS);
        }
        return super.inscribir(alumno, fechaInscripcion);
    }

    @Override
    public void mostrarEstado() {
        super.mostrarEstado();
        System.out.println("Plataforma: " + plataforma + " | Acceso hasta: " + formatearFecha(fechaLimiteAcceso));
    }
}