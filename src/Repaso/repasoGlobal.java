package Repaso;
import java.util.Scanner;

public class repasoGlobal {
    static void main() {
        //1) Declaració de variables (tipus nom;)

        int edat = 20;
        float pes = 11.2f;
        String nom;
        boolean casat = true;
        char grup;

        // 2) Declaració de constants (final tipus nom=valor;)

        final int NUM_ALUMNES = 10;

        // 3) Operacions aritmètiques (+,-,*,/%)

        edat = edat + 1;

        pes = pes + 20;

        // 4) Operacions booleans (&&,||,!,<,>,<=,>=,!=,==)

        boolean retirat = (edat > 60) && !casat;

        boolean menor = (edat <= 17 || (pes < 35));

        // 5) Operacions d'assignació (=,+=,-=,*=,/=,%=)
        edat = 44;
        edat += 5;
        pes *= 2;

        // 6) Estructures condicional (if, if else, if if-else else,switch,operador condicional)
        if (edat >= 18) {
        }

        if (edat >= 18) {
        } else {
        }

        if (edat < 5) {
        } else if (edat < 10) {
        } else {
        }

        switch (edat) {
            case 10: {break;}
            case 20: {break;}
            default: {}
        }
        boolean majorEdat = edat >= 18 ? true : false;
        String etiqueta = edat > 65 ? "JUBILAT" : "TREBALLANT";

        // 7) Estructures iteratives (bucles: while, do-while,for)
        //tots els bucles tenen tres parts : init, condició, update
        int x = 0;
        while (x < 10) {x++;}

        int y = 0;
        do {y++;}
        while (y < 10);

        for (int z = 0; z < 10; z++) {}

        for (int a = 0, b = 10; a < 5 && b > 5; a++, b--) {}

        // instruccions de sortida de bloc (continue,break)
        //bucle amb continue, imprimir: 0,1,2,3,4_,6,7,8,9

        for (int i = 0; i < 10; i++) {
            if (i == 5) {continue;}
            System.out.println(i);
        }

        //bucle amb break, imprimir: 0,1,2,3,4_,6,7,8,9
        for (int i = 0; i < 10; i++) {
            if (i == 5) {break;}
            System.out.println(i);
        }

        // 8) Operacions amb Strings

        nom = "DAVIDA TRANSFORMER";
        int llarg = nom.length();//16
        char c = nom.charAt(2); // 'A'
        int posA = nom.indexOf('a'); // 1
        int posA2 = nom.lastIndexOf('a');// 8
        String tros1 = nom.substring(3); // "da transformer";
        String tros2 = nom.substring(2, 5); //
        String minúscules = nom.toLowerCase(); //"PAQUITA"
        String nom2 = nom.replace('a', 'e'); // "DEVIDE TRENSFORMER"
        String nomComplet = nom + "" + "Pérez";//Paquita Pérez
        String nomComplet2 = nom.concat("Pérez");//Pquita Perez

        // 9) Arrays
        String[] germans = {"Papi", "Josepet", "Davida"};
        germans[3] = "David"; //canvia Davida per 'David'

        String[] fills = new String[5];
        for (int i = 0; i < fills.length; i++) {
            fills[1] = "fill" + 1;
        }
        int[][] a = {
                {2, 5, 6, 8},
                {1, 0, 7, 3},
                {0, 5, 1, 4}
        };
        int numFiles = a.length;//3
        int numcolumnes = a[0].length; //4

        int numSencer = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
            }

            // 10 Entrada de dades

            Scanner input = new Scanner(System.in);
            numSencer = input.nextInt();
            float numdecimals = input.nextFloat();
            boolean varBooleana = input.hasNextBoolean();
            String varString = input.next();
            String linia = input.nextLine();
            char varChar = input.next().charAt(0);

            // 11) Sortida de dades (print,println,printf)
            System.out.print("El meu nom és" + nom);
            System.out.println("Missatge amb salt de línia final");
            System.out.print("Missatge amb slat de línia./n");

            //printf utilitza símbols:%d,%f,%c,%n,%t

            System.out.printf("Missatge format amb %d", numSencer);
            System.out.printf("Missatge format amb %s", varString);
            System.out.printf("Missatge format amb %d i %s", numSencer, numSencer);
        }
        faCosa();
        int valorRetorna = retornaCosa();
        funcioAmbParametres(numSencer, 'a');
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
