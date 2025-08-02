package com.training.primitives;

public class Primitivos {
    public static void main(String[] args) {
        // enteros
        byte b = 100;               // 8 bits
        short s = 30000;            // 16 bits
        // son utiles de usar cuando hay millones de variables que sabemos no necesitan mucho espacio o bits
        int i = 2000000000;         // 32 bits
        long l = 9000000000000000000L; // 64 bits, sufijo 'L'

        // decimales
        float f = 3.14f;            // 32 bits, sufijo 'f'
        double d = 3.14159265359;   // 64 bits

        // caracter
        char c = 'A';               // 16 bits, lo usamos con comillas simples
                                    // las comillas dobles es unicamente para variables de tipo String

        // booleano
        boolean flag = true;

        // operaciones basicas
        int suma = b + s;
        long multiplicacion = i * 2L;
        double division = d / f;
        char siguienteLetra = (char) (c + 1);   // convierte el caracter a su valor en unicode, se le suma 1
                                                // y se vuelve a convertir a caracter, pasa de 65 a 66

        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c + " -> " + siguienteLetra);
        System.out.println("boolean: " + flag);

        System.out.println("suma (byte + short): " + suma);
        System.out.println("multiplicacion (int * 2L): " + multiplicacion);
        System.out.println("division (double / float): " + division);
    }
}
