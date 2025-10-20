
package hondacivic;

/**
 *
 * @author leonardo
 */
public class AutoMovil {
    // 1. Atributos Privados (Encapsulación)
    private String marca;
    private String modelo;
    private int año;
    private int velocidadActual;

    // 2. Constructor
    public AutoMovil(String marca, String modelo, int anio) {
        // Imprimir el nombre de la clase
        System.out.println("Constructor de AutoMóvil");
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.velocidadActual = 0;
    }

    // 3. Getters y Setters
    
    // Getters
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return año;
    }

    public int getVelocidadActual() {
        return velocidadActual;
    }

    // Setters
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAnio(int año) {
        this.año = año;
    }

    
    // 4. Métodos
    
    // Método 1: Acelerar
    public void acelerar(int incremento) {
        this.velocidadActual += incremento;
        System.out.println(this.marca + " " + this.modelo + " acelera. Velocidad actual: " + this.velocidadActual + " km/h.");
    }

    // Método 2: Frenar
    public void frenar(int decremento) {
        this.velocidadActual -= decremento;
        if (this.velocidadActual < 0) {
            this.velocidadActual = 0;
        }
        System.out.println(this.marca + " " + this.modelo + " frena. Velocidad actual: " + this.velocidadActual + " km/h.");
    }

    // Método 3: Mostrar Información
    public void mostrarInformacion() {
        System.out.println("Marca: " + this.marca + ", Modelo: " + this.modelo + ", Año: " + this.año + ", Velocidad: " + this.velocidadActual + " km/h.");
    }
    
    // Método 4 (A ser sobrescrito en la subclase)
    public void encenderMotor() {
        System.out.println("El motor del AutoMóvil genérico ha sido encendido.");
    }
}

