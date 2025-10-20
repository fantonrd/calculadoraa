package automovil;

/**
 *
 * @author leonardo
 */
// Clase principal AutoMovil
public class AutoMovil {
    // Atributos privados (Encapsulación)
    private String marca;
    private String modelo;
    private int año;
    private double velocidad;

    // Constructor
    public AutoMovil() {
        System.out.println("Constructor de AutoMovil");
    }

    // Métodos (4 en total)
    public void encender() {
        System.out.println("El automóvil está encendido.");
    }

    public void apagar() {
        System.out.println("El automóvil está apagado.");
    }

    public void acelerar() {
        velocidad += 10;
        System.out.println("El automóvil ha acelerado. Velocidad actual: " + velocidad + " km/h");
    }

    public void frenar() {
        velocidad -= 10;
        if (velocidad < 0) velocidad = 0;
        System.out.println("El automóvil ha frenado. Velocidad actual: " + velocidad + " km/h");
    }

    // Getters y Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }
}
