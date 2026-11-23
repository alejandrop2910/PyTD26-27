package Repaso;
import java.util.Scanner;

public class repasoGlobal {
    static void main() {
        // 1.- Declaración de variables

        int edad = 20;
        float peso = 11.2f;
        String nombre;
        boolean casado = true;
        char grupo;

        // 2.- Declaració de constantes (final)

        final int NUM_ALUMNES = 10;

        // 3.- Operaciones aritméticas (+ - * /)

        edad = edad + 1;

        peso = peso + 20;

        // 4) Operaciones booleanas (&&,||,!,<,>,<=,>=,!=,==)

        boolean retirado = (edad > 60) && !casado;

        boolean menorEdad = (edad <= 17 || (peso < 35));

        // 5) Operaciones de asignación (=,+=,-=,*=,/=,%=)
        edad = 44;
        edad += 5;
        peso *= 2;

        // 6) Estructuras condicional (if, if else, if, if-else, else, switch, Operador condicional)
        if (edad >= 18) {}

        if (edad >= 18) {}
        else {}

        if (edad < 5) {}
        else if (edad < 10) {}
        else {}

        switch (edad) {
            case 10: {break;}
            case 20: {break;}
            default: {}
        }
        boolean mayorEdad = edad >= 18 ? true : false;
        String etiqueta = edad > 65 ? "Jubilado" : "Trabajando";

        // 7.- Estructuras iterativas (bucles: while, do-while,for)

        int x = 0;
        while (x < 10) {x++;}

        int y = 0;
        do {y++;}
        while (y < 10);

        for (int z = 0; z < 10; z++) {}

        for (int a = 0, b = 10; a < 5 && b > 5; a++, b--) {}

        /* Instrucciones de salida de bloque (continue, break)
         Bucle con continue, imprimir: 0,1,2,3,4_,6,7,8,9 */

        for (int i = 0; i < 10; i++) {
            if (i == 5) {continue;}
            System.out.println(i);
        }

        // Bucle con break, imprimir: 0,1,2,3,4_,6,7,8,9
        for (int i = 0; i < 10; i++) {
            if (i == 5) {break;}
            System.out.println(i);
        }

        // 8.- Operaciones con Strings

        nombre = "DAVIDA TRANSFORMER";
        int largo = nombre.length();//16
        char c = nombre.charAt(2); // 'A'
        int posA = nombre.indexOf('a'); // 1
        int posA2 = nombre.lastIndexOf('a');// 8
        String trozo1 = nombre.substring(3); // "da transformer";
        String trozo2 = nombre.substring(2, 5); //
        String minusculas = nombre.toLowerCase(); //"PAQUITA"
        String nombre2 = nombre.replace('a', 'e'); // "DEVIDE TRENSFORMER"
        String nombreCompleto = nombre + "" + "Pérez";//Paquita Pérez
        String nombreCompleto2 = nombre.concat("Pérez");//Pquita Perez

        // 9) Arrays
        String[] hermanos = {"Papi", "Josepet", "Davida"};
        hermanos[3] = "David"; //canvia Davida per 'David'

        String[] hijos = new String[5];
        for (int i = 0; i < hijos.length; i++) {
            hijos[1] = "hijo" + 1;
        }
        int[][] a = {
                {2, 5, 6, 8},
                {1, 0, 7, 3},
                {0, 5, 1, 4}
        };
        int numFilas = a.length;//3
        int numColumnas = a[0].length; //4

        int numInt = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
            }

            // 10.- Entrada de datos

            Scanner input = new Scanner(System.in);
            numInt  = input.nextInt();
            float numDec = input.nextFloat();
            boolean varBool = input.hasNextBoolean();
            String varString = input.next();
            String Linea = input.nextLine();
            char varChar = input.next().charAt(0);

            // 11) Salida de datos (print, println, printf)
            System.out.print("El meu nombre és" + nombre);
            System.out.println("Missatge amb salt de línia final");
            System.out.print("Missatge amb slat de línia./n");

            //printf utilitza símbols:%d,%f,%c,%n,%t

            System.out.printf("Missatge format amb %d", numInt);
            System.out.printf("Missatge format amb %s", varString);
            System.out.printf("Missatge format amb %d i %s", numInt, numInt);
        }
        faCosa();
        int valorRetorna = retornaCosa();
        funcioAmbParametres(numInt, 'a');
    }
    // 12) Funcions (declaració, cridada,paràmetres)
    public static void faCosa() {}
    public static int retornaCosa() {return 0;}
    public static void funcioAmbParametres(int param1, char param2) {
    }
    public static void funcioRecursiva1(int pis) {
        if(pis==0) { System.out.println("Arribada"); //Cas base (sense recursius)
        } else {
            System.out.println("Baixant un pis");
            funcioRecursiva1(pis-1); //Recursivitat
        }

    }
}
