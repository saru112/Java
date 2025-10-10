package Slip1;

import Operation.Addition;
import Operation.Maximum;

public class MainProgram {
    public static void main(String[] args) {
        Addition addition = new Addition();
        Maximum maximum = new Maximum();

        int sum = addition.add(10, 20);
        float difference = addition.subtract(15.5f, 5.2f);
        int maxValue = maximum.max(45, 67);

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Maximum: " + maxValue);
    }
}

