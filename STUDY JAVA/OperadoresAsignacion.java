public class OperadoresAsignacion {
    public static void main(String[] args) {
        int num = 20;

        num += 5; 
        System.out.println("num += 5  " + num);
        num -= 3; 
        System.out.println("num -= 3  " + num);
        num *= 2; 
        System.out.println("num *= 2  " + num);
        num /= 4; 
        System.out.println("num /= 4  " + num);
        num %= 3; 
        System.out.println("num %= 3  " + num);
    }
}
/*
=  asigna un valor.
+= suma y asigna.
-= resta y asigna.
*=  multiplica y asigna.
/=  divide y asigna.
%=  módulo y asigna.

int num = 10;
num += 5; // num = 15
num *= 2; // num = 30

 */