import java.time.LocalDate;

public class TallerPresencial extends Curso {
    private int numeroAula;
    private String direccion;
    private int capacidadAula;

    public TallerPresencial(String nombreCurso, int horasTotales, double precioBase,
                            int numeroAula, String direccion, int capacidadAula) {
        super(nombreCurso, horasTotales, precioBase);
        this.numeroAula = numeroAula;
        this.direccion = direccion;
        this.capacidadAula = capacidadAula;
    }

    public int getNumeroAula() { return numeroAula; }
    public String getDireccion() { return direccion; }
    public int getCapacidadAula() { return capacidadAula; }

    @Override
    public String getTipo() { return "TALLER PRESENCIAL"; }

    // Solo valida el cupo del aula: no necesita conexión a internet
    @Override
    public boolean inscribir(Alumno alumno, LocalDate fechaInscripcion) {
        if (inscriptos.size() >= capacidadAula) {
            return rechazar(alumno, "cupo completo (" + inscriptos.size() + "/" + capacidadAula + ").");
        }
        return super.inscribir(alumno, fechaInscripcion);
    }

    @Override
    protected String getResumenInscriptos() {
        return resumenCupo(capacidadAula);
    }

    @Override
    public void mostrarEstado() {
        super.mostrarEstado();
        System.out.println("Aula: " + numeroAula + " | Dirección: " + direccion +
                " | Capacidad del aula: " + capacidadAula);
    }
}