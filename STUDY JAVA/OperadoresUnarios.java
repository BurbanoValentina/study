public class OperadoresUnarios {
    public static void main(String[] args) {
        int n = 7;
        boolean bandera = false;

        System.out.println("Positivo: " + (+n));
        System.out.println("Negativo: " + (-n));
        System.out.println("Pre-incremento: " + (++n));
        System.out.println("Post-decremento: " + (n--));
        System.out.println("Valor actual: " + n);
        System.out.println("Negación lógica: " + (!bandera));
    }
}
/*
+  indica positivo (no cambia el valor).
-  invierte el signo.
++ incremento (pre o post).
-- decremento (pre o post).
! negación lógica.

int n = 7;
System.out.println(-n); // -7
System.out.println(++n); // 8 (pre-incremento)

 */