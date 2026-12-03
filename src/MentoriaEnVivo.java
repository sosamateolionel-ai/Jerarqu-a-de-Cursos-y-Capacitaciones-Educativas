import java.time.LocalDate;

public class MentoriaEnVivo extends Curso {
    private static final double VELOCIDAD_MINIMA_MBPS = 5.0; // videollamada estable

    private String enlaceVideollamada;
    private int cupoMaximo;

    public MentoriaEnVivo(String nombreCurso, int horasTotales, double precioBase,
                          String enlaceVideollamada, int cupoMaximo) {
        super(nombreCurso, horasTotales, precioBase);
        this.enlaceVideollamada = enlaceVideollamada;
        this.cupoMaximo = cupoMaximo;
    }

    public String getEnlaceVideollamada() { return enlaceVideollamada; }
    public int getCupoMaximo() { return cupoMaximo; }

    @Override
    public String getTipo() { return "MENTORÍA EN VIVO"; }

    // Precio cerrado por lugar: no se aplican descuentos
    @Override
    protected double getPorcentajeDescuento() {
        return 0;
    }

    // Valida cupo y conectividad
    @Override
    public boolean inscribir(Alumno alumno, LocalDate fechaInscripcion) {
        if (inscriptos.size() >= cupoMaximo) {
            return rechazar(alumno, "cupo completo (" + inscriptos.size() + "/" + cupoMaximo + ").");
        }
        if (alumno.getVelocidadInternetMbps() < VELOCIDAD_MINIMA_MBPS) {
            return rechazarPorConexion(alumno, VELOCIDAD_MINIMA_MBPS);
        }
        return super.inscribir(alumno, fechaInscripcion);
    }

    @Override
    protected String getResumenInscriptos() {
        return resumenCupo(cupoMaximo);
    }

    @Override
    public void mostrarEstado() {
        super.mostrarEstado();
        System.out.println("Enlace: " + enlaceVideollamada + " | Cupo máximo: " + cupoMaximo);
    }
}