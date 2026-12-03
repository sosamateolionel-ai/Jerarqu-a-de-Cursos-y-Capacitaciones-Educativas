import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso grabado = new CursoGrabado("Java desde cero", 50, 60000,
                "Plataforma Edu", LocalDate.of(2027, 6, 30));
        Curso mentoria = new MentoriaEnVivo("Mentoría de arquitectura de software", 20, 120000,
                "https://meet.ejemplo.com/arq", 2);
        Curso taller = new TallerPresencial("Taller intensivo de bases de datos", 16, 90000,
                12, "Calle Falsa 456", 2);

        Alumno ana = new Alumno("Ana", 10);
        Alumno bruno = new Alumno("Bruno", 3);
        Alumno carla = new Alumno("Carla", 20);
        Alumno diego = new Alumno("Diego", 1.5);

        LocalDate hoy = LocalDate.of(2026, 12, 2);

        System.out.println("=== INSCRIPCIONES ===");
        grabado.inscribir(ana, hoy);
        grabado.inscribir(diego, hoy);                         // conexión insuficiente
        grabado.inscribir(bruno, LocalDate.of(2027, 7, 15));   // acceso vencido
        grabado.inscribir(ana, hoy.plusDays(3));               // duplicada
        System.out.println();

        mentoria.inscribir(ana, hoy);
        mentoria.inscribir(bruno, hoy);                        // conexión insuficiente
        mentoria.inscribir(carla, hoy);
        mentoria.inscribir(diego, hoy);                        // cupo completo
        System.out.println();

        taller.inscribir(bruno, hoy);
        taller.inscribir(diego, hoy);                          // la conexión no importa
        taller.inscribir(ana, hoy);                            // cupo completo

        System.out.println("\n=== ESTADO DE LA OFERTA ACADÉMICA ===\n");
        Curso[] oferta = { grabado, mentoria, taller };
        double recaudacion = 0;
        int inscripciones = 0;
        for (Curso c : oferta) {
            c.mostrarEstado();
            System.out.println();
            recaudacion += c.calcularCostoFinal() * c.getCantidadInscriptos();
            inscripciones += c.getCantidadInscriptos();
        }

        System.out.println("------------------------------------");
        System.out.println("Total de inscripciones: " + inscripciones);
        System.out.printf("Recaudación proyectada: $%.2f%n", recaudacion);
    }
}