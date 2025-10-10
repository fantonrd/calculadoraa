
package tv;

/**
 *
 * @author leonardo
 */
public class prueba {
    public static void main(String[] args) {
        // Crear 3 instancias de la clase Tv
        Tv tv1 = new Tv();
        Tv tv2 = new Tv();
        Tv tv3 = new Tv();

        // Asignar valores a los atributos
        tv1.marca = "Samsung";
        tv1.tamaño = 55;
        tv1.canal = 5;
        tv1.volumen = 10;
        
        
        tv2.marca = "LG";
        tv2.tamaño = 42;
        tv2.canal = 7;
        tv2.volumen = 15;

        tv3.marca = "Sony";
        tv3.tamaño = 65;
        tv3.canal = 12;
        tv3.volumen = 20;

        // Invocar los métodos
        System.out.println("=== Televisor 1 ===");
        tv1.encendido(); 
        tv1.cambiarCanal(10);
        tv1.subirVolumen();
        tv1.apagar();

        System.out.println("\n=== Televisor 2 ===");
        tv2.encendido(); 
        tv2.cambiarCanal(25);
        tv2.subirVolumen();
        tv2.apagar();

        System.out.println("\n=== Televisor 3 ===");
        tv3.encendido();
        tv3.cambiarCanal(8);
        tv3.subirVolumen();
        tv3.apagar();
    }
}



    

