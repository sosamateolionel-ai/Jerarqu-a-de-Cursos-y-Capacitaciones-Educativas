import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Curso {
    private static final int HORAS_PARA_DESCUENTO = 40;
    private static final double DESCUENTO_CARGA_HORARIA = 0.10; // 10% en cursos largos

    protected String nombreCurso;
    protected int horasTotales;
    protected double precioBase;
    protected List<Alumno> inscriptos;

    public Curso(String nombreCurso, int horasTotales, double precioBase) {
        this.nombreCurso = nombreCurso;
        this.horasTotales = horasTotales;
        this.precioBase = precioBase;
        this.inscriptos = new ArrayList<>();
    }

    public String getNombreCurso() { return nombreCurso; }
    public int getHorasTotales() { return horasTotales; }
    public double getPrecioBase() { return precioBase; }
    public int getCantidadInscriptos() { return inscriptos.size(); }

    public String getTipo() { return "CURSO"; }

    // Regla general: descuento por carga horaria. Las subclases la ajustan.
    protected double getPorcentajeDescuento() {
        return horasTotales >= HORAS_PARA_DESCUENTO ? DESCUENTO_CARGA_HORARIA : 0;
    }

    public double calcularCostoFinal() {
        return precioBase * (1 - getPorcentajeDescuento());
    }

    // Inscripción general: evita duplicados. Las subclases agregan sus validaciones antes.
    public boolean inscribir(Alumno alumno, LocalDate fechaInscripcion) {
        if (estaInscripto(alumno)) {
            return rechazar(alumno, "ya figura entre los inscriptos.");
        }
        inscriptos.add(alumno);
        System.out.println("[INSCRIPTO] " + alumno.getNombre() + " en \"" + nombreCurso +
                "\" | Costo final: $" + String.format("%.2f", calcularCostoFinal()));
        return true;
    }

    protected boolean estaInscripto(Alumno alumno) {
        for (Alumno a : inscriptos) {
            if (a.getNombre().equals(alumno.getNombre())) return true;
        }
        return false;
    }

    protected boolean rechazar(Alumno alumno, String motivo) {
        System.out.println("[RECHAZADO] " + alumno.getNombre() + " -> \"" + nombreCurso + "\": " + motivo);
        return false;
    }

    protected boolean rechazarPorConexion(Alumno alumno, double minimoMbps) {
        return rechazar(alumno, "conexión insuficiente (" +
                String.format("%.2f", alumno.getVelocidadInternetMbps()) + " Mbps, mínimo " +
                String.format("%.2f", minimoMbps) + " Mbps).");
    }

    protected String formatearFecha(LocalDate fecha) {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    // Texto de inscriptos para cursos con cupo
    protected String resumenCupo(int cupo) {
        int n = inscriptos.size();
        return n + "/" + cupo + (n >= cupo ? " (cupo completo)"
                : " (" + (cupo - n) + " lugar(es) disponible(s))");
    }

    protected String getResumenInscriptos() {
        return String.valueOf(inscriptos.size());
    }

    private String listarAlumnos() {
        List<String> nombres = new ArrayList<>();
        for (Alumno a : inscriptos) nombres.add(a.getNombre());
        return nombres.isEmpty() ? "-" : String.join(", ", nombres);
    }

    public void mostrarEstado() {
        System.out.println("--- [" + getTipo() + "] " + nombreCurso + " ---");
        System.out.println("Carga horaria: " + horasTotales + " h | Precio base: $" +
                String.format("%.2f", precioBase) + " | Descuento: " +
                String.format("%.0f%%", getPorcentajeDescuento() * 100) +
                " | Costo final: $" + String.format("%.2f", calcularCostoFinal()));
        System.out.println("Inscriptos: " + getResumenInscriptos() + " | Alumnos: " + listarAlumnos());
    }
}