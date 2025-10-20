package automovil;

/**
 *
 * @author leonardo
 */
public class HondaCivic {
    
    // Clase hija HondaCivic
public class Hondacivic extends AutoMovil {

    // Constructor
    public Hondacivic() {
        System.out.println("Constructor de HondaCivic");
    }

    // Sobrescribir dos métodos
    @Override
    public void encender() {
        System.out.println("El Honda Civic se ha encendido con botón de arranque.");
    }

    @Override
    public void acelerar() {
        setVelocidad(getVelocidad() + 20);
        System.out.println("El Honda Civic acelera rápidamente. Velocidad actual: " + getVelocidad() + " km/h");
    }
}

    
}
