package com.sde;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Create a Scanner object to read input from the console
        Scanner scanner = new Scanner(System.in);
        char operator;
        double number1, number2, result;

        // Use a loop to allow multiple calculations
        while (true) {
            System.out.print("Enter an operator (+, -, *, /) or 'q' to quit: ");
            operator = scanner.next().charAt(0);


            if (operator == 'q' || operator == 'Q') {
                System.out.println("Exiting Calculator. Goodbye! 👋");
                break;
            }


            System.out.print("Enter the first number: ");
            number1 = scanner.nextDouble();

            System.out.print("Enter the second number: ");
            number2 = scanner.nextDouble();

            switch (operator) {
                case '+':
                    result = add(number1, number2);
                    System.out.println(number1 + " + " + number2 + " = " + result);
                    break;

                case '-':
                    result = subtract(number1, number2);
                    System.out.println(number1 + " - " + number2 + " = " + result);
                    break;

                case '*':
                    result = multiply(number1, number2);
                    System.out.println(number1 + " * " + number2 + " = " + result);
                    break;

                case '/':

                    if (number2 == 0) {
                        System.out.println("Error! Cannot divide by zero.");
                    } else {
                        result = divide(number1, number2);
                        System.out.println(number1 + " / " + number2 + " = " + result);
                    }
                    break;


                default:
                    System.out.println("Invalid operator! Please use +, -, *, or /.");
                    break;
            }
            System.out.println("-------------------------------------");
        }


        scanner.close();
    }

    public static double add(double num1, double num2) {
        return num1 + num2;
    }

    public static double subtract(double num1, double num2) {
        return num1 - num2;
    }


    public static double multiply(double num1, double num2) {
        return num1 * num2;
    }


    public static double divide(double num1, double num2) {
        return num1 / num2;
    }
}