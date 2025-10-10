package calculadora;

/**
 *
 * @author leonardo
 */
public class Calculadora {
    
    // Método sumar con 2 parámetros
    public int sumar(int a, int b) {
        return a + b;
    }

    // Sobrecarga: sumar con 3 parámetros
    public int sumar(int a, int b, int c) {
        return a + b + c;
    }

    // Sobrecarga: sumar con 4 parámetros
    public int sumar(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    // Método restar con 2 parámetros
    public int restar(int a, int b) {
        return a - b;
    }

    // Sobrecarga: restar con 3 parámetros
    public int restar(int a, int b, int c) {
        return a - b - c;
    }

    // Sobrecarga: restar con 4 parámetros
    public int restar(int a, int b, int c, int d) {
        return a - b - c - d;
    }

    // Método multiplicar con 2 parámetros
    public int multiplicar(int a, int b) {
        return a * b;
    }

    // Sobrecarga: multiplicar con 3 parámetros
    public int multiplicar(int a, int b, int c) {
        return a * b * c;
    }

    // Sobrecarga: multiplicar con 4 parámetros
    public int multiplicar(int a, int b, int c, int d) {
        return a * b * c * d;
    }

    // Método dividir con 2 parámetros (sin sobrecarga)
    public double dividir(int a, int b) {
        if (b == 0) {
            System.out.println("Error: No se puede dividir entre cero.");
            return 0; // o podrías lanzar una excepción
        }
        return (double) a / b;
    }
}

    
    

