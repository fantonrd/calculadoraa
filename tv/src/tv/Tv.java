
package tv;

/**
 *
 * @author leonardo
 */
public class Tv {

    //acciones a realizar 
       String marca;
       int tamaño;//pulgadas de la tv
       int canal;
       int volumen;
       boolean encedido;
       boolean apagar;
     //metodos
       public void encendido(){
           encedido = true;
           System.out.println("La TV está encendida.");
       }
       
       public void apagar(){
        encedido = false;
        System.out.println("La TV está apagada.");
        }
       
       public void cambiarCanal(int nuevoCanal) {
        if (encedido) {
            canal = nuevoCanal;
            System.out.println("Cambiando al canal " + canal + ".");
        } else {
            System.out.println("No se puede cambiar de canal. La TV está apagada.");
        }
    }

       
       public void subirVolumen() {
        if (encedido) {
            volumen++;
            System.out.println("Subiendo el volumen a " + volumen + ".");
        } else {
            System.out.println("No se puede subir el volumen. La TV está apagada.");
        }
    }
    }
    

