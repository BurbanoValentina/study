public class OperadoresLogicos {
    public static void main(String[] args) {
        boolean a = true, b = false;

        System.out.println("a && b: " + (a && b));
        System.out.println("a || b: " + (a || b));
        System.out.println("!a: " + (!a));
        System.out.println("!b: " + (!b));
    }
}
/*
boolean a = true, b = false;
System.out.println(a && b); // false
System.out.println(a || b); // true
System.out.println(!a); // false

&&  AND lógico (verdadero si ambas condiciones lo son).
||  OR lógico (verdadero si al menos una lo es).
!  NOT lógico (invierte el valor).

 */