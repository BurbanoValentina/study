public class OperadoresAritmeticos {
    public static void main(String[] args) {
        int a = 10, b = 3;

        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División: " + (a / b));
        System.out.println("Módulo (residuo): " + (a % b));
        
        /*int a = 10, b = 3;
        System.out.println(a + b); // 13
        System.out.println(a % b); // 1 (residuo)*/

        a++;
        b--;
        System.out.println("Incremento (aumenta en 1): " + a);
        System.out.println("Decremento (disminuye en 1): " + b);
    }
}
