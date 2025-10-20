
package hondacivic;

/**
 *
 * @author leonardo
 */
public class test {
    
    public static void main(String[] args) {
        
        System.out.println("--- Creando HondaCivic (2023) ---");
        // Al crear la instancia, se ejecutan ambos constructores
        HondaCivic miCivic = new HondaCivic(2023);
        
        System.out.println("\n--- Probando Métodos ---");
        
        // Uso de método Sobrescrito (encenderMotor)
        miCivic.encenderMotor(); 
        
        // Uso de método Sobrescrito (acelerar)
        // Llama a la versión de HondaCivic, que a su vez llama a la de AutoMovil
        miCivic.acelerar(10); 
        
        // Uso de método Heredado (frenar)
        miCivic.frenar(5);
        
        // Uso de método Heredado (mostrarInformacion)
        miCivic.mostrarInformacion(); 
    }
}

