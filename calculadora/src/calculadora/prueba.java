package calculadora;

/**
 *
 * @author leonardo
 */
public class prueba {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("Suma (2): " + calc.sumar(5, 3));
        System.out.println("Suma (3): " + calc.sumar(5, 3, 2));
        System.out.println("Suma (4): " + calc.sumar(5, 3, 2, 1));

        System.out.println("Resta (2): " + calc.restar(10, 4));
        System.out.println("Resta (3): " + calc.restar(20, 5, 3));
        System.out.println("Resta (4): " + calc.restar(30, 5, 3, 2));

        System.out.println("Multiplicación (2): " + calc.multiplicar(4, 3));
        System.out.println("Multiplicación (3): " + calc.multiplicar(2, 3, 4));
        System.out.println("Multiplicación (4): " + calc.multiplicar(2, 3, 4, 5));

        System.out.println("División: " + calc.dividir(10, 2));
        System.out.println("División entre cero: " + calc.dividir(10, 0));
    }
}

