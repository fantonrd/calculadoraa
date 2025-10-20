
package hondacivic;

/**
 *
 * @author leonardo
 */
public class HondaCivic extends AutoMovil {

    // Constructor de HondaCivic
    public HondaCivic(int anio) {
        // Llama al constructor de la superclase (AutoMovil)
        super("Honda", "Civic", anio);
        
        // Imprimir el nombre de la clase
        System.out.println("Constructor de HondaCivic");
    }

    // Sobrescritura de dos métodos:

    // 1. Sobreescribe el método encenderMotor()
    @Override
    public void encenderMotor() {
        System.out.println("El Honda Civic v-TEC ha encendido su motor. ¡Listo para la carretera!");
    }

    // 2. Sobreescribe el método acelerar()
    @Override
    public void acelerar(int incremento) {
        int velocidadAnterior = getVelocidadActual();
        // Llama al método acelerar de la superclase
        super.acelerar(incremento + 5); // Agrega un bono de +5 km/h por ser "deportivo"
        System.out.println("El Civic aceleró agresivamente. Cambio de velocidad: " + velocidadAnterior + " -> " + getVelocidadActual() + " km/h.");
    }
    
    // Método específico de HondaCivic (opcional)
    public void activarModoEco() {
        System.out.println("Modo Económico activado. Conducción suave.");
    }
}

    

