public class CondicionalAnidado {
    public static void main(String[] args) {
        int edad = 25;
        boolean tieneLicencia = true;

        if (edad >= 18) {
            if (tieneLicencia) {
                System.out.println("Puedes conducir");
            } else {
                System.out.println("Necesitas licencia para conducir");
            }
        } else {
            System.out.println("Eres menor de edad, no puedes conducir");
        }
    }
}
//Un if dentro de otro.