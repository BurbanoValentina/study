public class OperadoresBits {
    public static void main(String[] args) {
        int a = 5;   
        int b = 3;   

        System.out.println("a & b: " + (a & b));  
        System.out.println("a | b: " + (a | b));  
        System.out.println("a ^ b: " + (a ^ b));  
        System.out.println("~a: " + (~a));        
        System.out.println("a << 1: " + (a << 1)); 
        System.out.println("a >> 1: " + (a >> 1)); 
    }
}
/*
&  AND bit a bit.
|  OR bit a bit.
^  XOR bit a bit (exclusivo).
~  NOT bit a bit (invierte todos los bits).
<<  desplazamiento a la izquierda (multiplica por 2 cada vez).
>>  desplazamiento a la derecha (divide por 2 cada vez).
>>>  desplazamiento a la derecha sin signo.

int a = 5; // 0101 en binario
int b = 3; // 0011 en binario

System.out.println(a & b); // 1 → 0001
System.out.println(a | b); // 7 → 0111
System.out.println(a << 1); // 10 → desplaza a la izquierda

 */