package com.training.methods;

public class Varargs {
    public static void main(String[] args) {
        sum(1, 2, 3, 4, 5, 6, 7);
        m1();
        m1("A");
        System.out.println();
        m1("A", "B");
        System.out.println();
        m1("A", "B", "C");
    }
//    public static void m1(int n, String... args){}
    // varargs debe ser el ultimo parametro en la definicion del metodo
//    public static void m1(String... args, int n){}
//    public static void m2(String[] args){} // esto no es varargs

    public static void m1(String... args) { // varargs
        for (int i = 0; i < args.length; i++) {
            System.out.println(args[i]);
        }
        // los bucles hacen lo mismo
        for (String s : args) {
            System.out.println(s);
        }
    }

    public static void sum(int x, int y) {};
    public static void sum(int x, int y, int z) {};
    public static void sum(int x, int y, int z, int xx) {};
    public static void sum(int x, int y, int z, int xx, int xy) {}; // esto no es escalable

    public static int sum(int... args) {
        int result = 0;
        for (int val : args) {
            result += val;
        }

        System.out.println(result);
        return result;
    }
}
