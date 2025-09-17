package com.practice.printer;

public class NumberPrinter {

    public static void print() {
        for (int i = 1; i <= 100; i++) {
            String output = "";
            if (i % 3 == 0)
                output += "fizz";
            if (i % 5 == 0)
                output += "buzz";
            if (output.isEmpty()) {
                System.out.println(i);
            } else {
                System.out.println(output);
            }
        }
    }

}
