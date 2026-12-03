public class Alumno {
    private String nombre;
    private double velocidadInternetMbps;

    public Alumno(String nombre, double velocidadInternetMbps) {
        this.nombre = nombre;
        this.velocidadInternetMbps = velocidadInternetMbps;
    }

    public String getNombre() { return nombre; }
    public double getVelocidadInternetMbps() { return velocidadInternetMbps; }
}