package com.progra1;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

      
        //DECLARACIÓN Y USO DE VARIABLES
 
        System.out.println("===== DECLARACIÓN DE VARIABLES =====");

        System.out.print("Ingrese un número entero: ");
        int numeroEntero = scanner.nextInt();

        System.out.print("Ingrese un número decimal (double): ");
        double numeroDouble = scanner.nextDouble();
        scanner.nextLine(); 

        System.out.print("Ingrese un texto: ");
        String textoUsuario = scanner.nextLine();

        System.out.print("Ingrese un valor booleano (true/false): ");
        boolean valorBooleano = scanner.nextBoolean();

        System.out.println("\nValores ingresados:");
        System.out.println("Entero: " + numeroEntero);
        System.out.println("Double: " + numeroDouble);
        System.out.println("Texto: " + textoUsuario);
        System.out.println("Booleano: " + valorBooleano);

       
        // OPERACIONES MATEMÁTICAS

        System.out.println("\n===== OPERACIONES MATEMÁTICAS =====");

        System.out.print("Ingrese el valor A: ");
        int a = scanner.nextInt();

        System.out.print("Ingrese el valor B: ");
        int b = scanner.nextInt();

        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));

        if (b != 0) {
            System.out.println(a + " / " + b + " = " + (a / b)
                    + " (La división entera elimina decimales)");
        } else {
            System.out.println("No se puede dividir entre cero.");
        }

        double d1 = a;
        double d2 = b;
        float f1 = a;
        float f2 = b;
        short s1 = (short) a;
        short s2 = (short) b;
        byte by1 = (byte) a;
        byte by2 = (byte) b;

        System.out.println("\nDivisión usando double: " + (d1 / d2));
        System.out.println("División usando float: " + (f1 / f2));
        System.out.println("Suma usando short: " + (s1 + s2));
        System.out.println("Suma usando byte: " + (by1 + by2));

        
        //OPERACIONES LÓGICAS Y COMPARACIONES
   
        System.out.println("\n===== COMPARACIONES =====");

        System.out.println("¿" + a + " es mayor que " + b + "? → " + (a > b));
        System.out.println("¿" + a + " es menor que " + b + "? → " + (a < b));
        System.out.println("¿" + a + " es igual a " + b + "? → " + (a == b));

        System.out.println("\n===== OPERADORES LÓGICOS =====");
        System.out.println("(" + a + " > 0 AND " + b + " > 0) → " + (a > 0 && b > 0));
        System.out.println("(" + a + " > 0 OR " + b + " > 0) → " + (a > 0 || b > 0));

        
        // CLASIFICACIÓN DE EDAD
       
        System.out.println("\n===== CLASIFICACIÓN DE EDAD =====");

        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();

        if (edad < 12) {
            System.out.println("Clasificación: Niño");
        } else if (edad <= 17) {
            System.out.println("Clasificación: Adolescente");
        } else if (edad <= 59) {
            System.out.println("Clasificación: Adulto");
        } else {
            System.out.println("Clasificación: Adulto mayor");
        }

    
        // DÍAS DE LA SEMANA
       
        System.out.println("\n===== DÍA DE LA SEMANA =====");

        System.out.print("Ingrese un número del 1 al 7: ");
        int dia = scanner.nextInt();

        switch (dia) {
            case 1:
                System.out.println("Día seleccionado: Lunes");
                break;
            case 2:
                System.out.println("Día seleccionado: Martes");
                break;
            case 3:
                System.out.println("Día seleccionado: Miércoles");
                break;
            case 4:
                System.out.println("Día seleccionado: Jueves");
                break;
            case 5:
                System.out.println("Día seleccionado: Viernes");
                break;
            case 6:
                System.out.println("Día seleccionado: Sábado");
                break;
            case 7:
                System.out.println("Día seleccionado: Domingo");
                break;
            default:
                System.out.println("Número inválido.");
        }

    
        // VERIFICACIÓN DE ACCESO
      
        scanner.nextLine(); 

        System.out.println("\n===== INICIO DE SESIÓN =====");

        String usuarioCorrecto = "Yesmy";
        String contraseñaCorrecta = "3112";

        System.out.print("Ingrese usuario: ");
        String usuario = scanner.nextLine();

        System.out.print("Ingrese contraseña: ");
        String contraseña = scanner.nextLine();

        if (usuario.equals(usuarioCorrecto)) {
            if (contraseña.equals(contraseñaCorrecta)) {
                System.out.println("Acceso concedido");
            } else {
                System.out.println("Contraseña incorrecta");
            }
        } else {
            System.out.println("Usuario no registrado");
        }

        scanner.close();

        System.out.println("\n===== FIN DEL PROGRAMA =====");
    }
}