package Recursion;

public class Factorial {
    public static void main(String[] args) {
        System.out.println("Recursion.Factorial is: " + factorial(7));
        printRec(5);
        System.out.println("Power of: " + powCalculator(2,4));
    }
    private static int factorial(int number) {
        if (number == 1) return 1;
        return number * factorial(number-1);
    }
    private static void printRec(int steps) {
        if (steps == 0) return;
        System.out.println("Take a step");
        printRec(steps-1);
    }
    private static int powCalculator(int number,int power) {
        if (power == 0) return 1;
        return number * powCalculator(number,power-1);
    }
}
