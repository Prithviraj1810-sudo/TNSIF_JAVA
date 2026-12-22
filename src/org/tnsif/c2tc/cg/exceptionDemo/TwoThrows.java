package org.tnsif.c2tc.cg.exceptionDemo;

public class TwoThrows {

    static int number() throws Exception {
        int[] arr = new int[4];
        int arrlength = arr[6]; // Throws ArrayIndexOutOfBoundsException
        return arrlength;
    }

    static int next() throws ArithmeticException {
        int number = 50 / 0;    // Throws ArithmeticException
        System.out.println("error");
        return number;
    }

    public static void main(String[] args) {
        // First independent try-catch block
        try {
            number();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught in number(): " + e);
        } catch (Exception e) {
            System.out.println("General error in number(): " + e);
        }

        // Second independent try-catch block (always runs)
        try {
            next();
        } catch (ArithmeticException e) {
            System.out.println("Caught in next(): " + e.getMessage());
        }
    }
}
