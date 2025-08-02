package com.training.primitives;

public class VariablesAndPrimitivesDataTypes {
    public static void integerLiterals(){
        int a = 10;     // decimal
        int b = 0b1010; // binary, prefijo '0b' o '0B'
        int c = 012;    // octal, prefijo '0'
        int d = 0xa;    // hexadecimal, prefijo '0x' o '0X'

        System.out.println(a + ", "+ b + ", "+c+ ", "+d);
    }
    public static void screenOutput(){
        String name = "James";
        int age = 23;
        double salary = 50_000.0;
        // Details: James, 23, 50000.0
        String output = "Details: "+name+", "+age+", "+salary;
        System.out.println(output);
    }
    public static void main(String[] args) {
        screenOutput();
        integerLiterals();

        int age = 25;
        System.out.println(age);

        int ageOfCar;
        int numberOfChildren;
        //char c = 9;

        // valid identifiers
       int a£€_23, _29, Z, thisIsAnExampleOfAVeryLongVariableName, €2_, $4;

        // invalid identifiers
       /* int 9age;
        int abc def;
        int d
               j;*/

        short s1 = 5_000;
        // error, se pasa
        //short s2 = 50_000;

        // decimal
        int dec = 30;
        System.out.println(dec);

        // hex = 16 + 14
        int hex = 0x1E;
        System.out.println(hex);

        // binary = 16 + 8 + 4 + 2
        int bin = 0b11110;
        System.out.println(bin);
    }
}
