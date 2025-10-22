package org.example;

import org.example.calculatorApp.Calculator;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
         Scanner sc = new Scanner(System.in);

        System.out.println("ilk ededi daxil et:");
        double number1 = sc.nextDouble();
        System.out.println("ikinci  ededi daxil et:");
        double number2 = sc.nextDouble();
        System.out.println(calculator.calculate(number1,number2, calculator.menuData()));







    }
}