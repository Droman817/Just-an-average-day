package org.example;

public class App {

    public static void main(String[] args) {

        NumberCalculator calculator = new NumberCalculator();

        int[] nums = {2, 4, 6, 8, 10};

        System.out.println(calculator.maximumUsingForLoop(nums));
        System.out.println(calculator.minimumUsingForLoop(nums));
        System.out.println(calculator.sumUsingForLoop(nums));
        System.out.println(calculator.averageUsingForLoop(nums));

        System.out.println(calculator.maximumUsingStream(nums));
        System.out.println(calculator.minimumUsingStream(nums));
        System.out.println(calculator.sumUsingStream(nums));
        System.out.println(calculator.averageUsingStream(nums));
    }
}