package proyecto3;
import java.util.Scanner;
public class Proyecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float ejemplo = 4.67f;
        int ejemplo2 = (int)ejemplo; 
        int contadorCorrectas = 0;
        int contadorIncorrectas = 0;
        String incorrecto = "Respuesta incorrecta, prueba de nuevo";
        // Respuestas correctas 
        int r1 = 4;  
        int r2 = 1;  
        int r3 = 1;  
        int r4 = 4; 
        int r5 = 3;  
        int r6 = 4;  
        int r7 = 3;  
        int r8 = 2;  
        int r9 = 3;         
        int answer = 0;

        // ---------------- PREGUNTA 1 ----------------
        
        System.out.println("¿En qué equipo juega Mbappé?");
        System.out.println("1- Barcelona");
        System.out.println("2- Cádiz");
        System.out.println("3- Ubrique FC");
        System.out.println("4- Real Madrid");

        while (answer != r1) {

            answer = sc.nextInt();

            switch (answer) {
                case 4 -> System.out.println("Respuesta correcta");
                case 1, 2, 3 -> {
                    System.out.println(incorrecto);
                    contadorIncorrectas++;
                }
                default -> System.out.println("ERROR");
            }

            if (answer == r1) contadorCorrectas++;
        }

        // ---------------- PREGUNTA 2 ----------------

        answer = 0;
        System.out.println("¿De qué color es el caballo blanco de Santiago?");
        System.out.println("1- Blanco");
        System.out.println("2- Negro");
        System.out.println("3- Amarillo");
        System.out.println("4- Variado");

        while (answer != r2) {

            answer = sc.nextInt();

            switch (answer) {
                case 1 -> System.out.println("Respuesta correcta");
                case 2, 3, 4 -> {
                    System.out.println(incorrecto);
                    contadorIncorrectas++;
                }
                default -> System.out.println("ERROR");
            }

            if (answer == r2) contadorCorrectas++;
        }

        // ---------------- PREGUNTA 3 ----------------

        answer = 0;
        System.out.println("¿En qué instituto estamos?");
        System.out.println("1- Los Remedios");
        System.out.println("2- Las Cumbres");
        System.out.println("3- Los Pirineos");
        System.out.println("4- Las Soluciones");

        while (answer != r3) {

            answer = sc.nextInt();

            switch (answer) {
                case 1 -> System.out.println("Respuesta correcta");
                case 2, 3, 4 -> {
                    System.out.println(incorrecto);
                    contadorIncorrectas++;
                }
                default -> System.out.println("ERROR");
            }

            if (answer == r3) contadorCorrectas++;
        }

        // ---------------- PREGUNTA 4 ----------------

        answer = 0;
        System.out.println("¿Qué ciclo estamos cursando?");
        System.out.println("1- TECO");
        System.out.println("2- Ayuda a las personas mayores");
        System.out.println("3- DAM");
        System.out.println("4- DAW");

        while (answer != r4) {

            answer = sc.nextInt();

            switch (answer) {
                case 4 -> System.out.println("Respuesta correcta");
                case 1, 2, 3 -> {
                    System.out.println(incorrecto);
                    contadorIncorrectas++;
                }
                default -> System.out.println("ERROR");
            }

            if (answer == r4) contadorCorrectas++;
        }

        // ---------------- PREGUNTA 5 ----------------

        answer = 0;
        System.out.println("¿Cómo se llama el maestro?");
        System.out.println("1- Julio");
        System.out.println("2- Adolfo");
        System.out.println("3- Fran");
        System.out.println("4- Mario");

        while (answer != r5) {

            answer = sc.nextInt();

            switch (answer) {
                case 3 -> System.out.println("Respuesta correcta");
                case 1, 2, 4 -> {
                    System.out.println(incorrecto);
                    contadorIncorrectas++;
                }
                default -> System.out.println("ERROR");
            }

            if (answer == r5) contadorCorrectas++;
        }

        // ---------------- PREGUNTA 6 ----------------

        answer = 0;
        System.out.println("¿Cómo se llama el maestro que dice 'chavales'?");
        System.out.println("1- Juan Manuel");
        System.out.println("2- Juan Alberto");
        System.out.println("3- Juan Antonio");
        System.out.println("4- Juan Carlos");

        while (answer != r6) {

            answer = sc.nextInt();

            switch (answer) {
                case 4 -> System.out.println("Respuesta correcta");
                case 1, 2, 3 -> {
                    System.out.println(incorrecto);
                    contadorIncorrectas++;
                }
                default -> System.out.println("ERROR");
            }

            if (answer == r6) contadorCorrectas++;
        }

        // ---------------- PREGUNTA 7 ----------------

        answer = 0;
        System.out.println("¿Cuánto suma 7 + 1000?");
        System.out.println("1- 17");
        System.out.println("2- 107");
        System.out.println("3- 1007");
        System.out.println("4- 10007");

        while (answer != r7) {

            answer = sc.nextInt();

            switch (answer) {
                case 3 -> System.out.println("Respuesta correcta");
                case 1, 2, 4 -> {
                    System.out.println(incorrecto);
                    contadorIncorrectas++;
                }
                default -> System.out.println("ERROR");
            }

            if (answer == r7) contadorCorrectas++;
        }

        // ---------------- PREGUNTA 8 ----------------

        answer = 0;
        System.out.println("¿A qué se parece la entrada de Puerto Serrano?");
        System.out.println("1- El Gastor");
        System.out.println("2- Miami");
        System.out.println("3- Madrid");
        System.out.println("4- Londres");

        while (answer != r8) {

            answer = sc.nextInt();

            switch (answer) {
                case 2 -> System.out.println("Respuesta correcta");
                case 1, 3, 4 -> {
                    System.out.println(incorrecto);
                    contadorIncorrectas++;
                }
                default -> System.out.println("ERROR");
            }

            if (answer == r8) contadorCorrectas++;
        }

        // ---------------- PREGUNTA 9 ----------------

        answer = 0;
        System.out.println("¿A qué hora salimos hoy del instituto?");
        System.out.println("1- 3 AM");
        System.out.println("2- 6 PM");
        System.out.println("3- 3 PM");
        System.out.println("4- No salimos");

        while (answer != r9) {

            answer = sc.nextInt();

            switch (answer) {
                case 3 -> System.out.println("Respuesta correcta");
                case 1, 2, 4 -> {
                    System.out.println(incorrecto);
                    contadorIncorrectas++;
                }
                default -> System.out.println("ERROR");
            }

            if (answer == r9) contadorCorrectas++;
        }

        // ---------------- RESULTADOS ----------------
        
        System.out.println("");
        System.out.println("===== RESULTADOS FINALES =====");
        System.out.println("Correctas: " + contadorCorrectas);
        System.out.println("Incorrectas: " + contadorIncorrectas);

    }
}
