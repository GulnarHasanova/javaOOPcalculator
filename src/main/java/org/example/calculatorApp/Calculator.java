package org.example.calculatorApp;

import java.util.Scanner;

public class Calculator {

    public double calculate (double number1,double number2,char operator){
        double result = switch (operator) {
            case '+' -> number1 + number2;
            case '-' -> number1 - number2;
            case '*' -> number1 * number2;
            case '/' -> {
                if(number2==0){
                    System.out.println("0-a bolmek olmaz");
                    yield 0;
                }
                else{
                  yield   number1 /number2;
                }

            }
            default -> {
                System.out.println("Invalid operation");
                yield 0;
            }


        };
        return result;

    }

    public  char menuData(){
        char selection;
        System.out.println("istifade etmek istediyiniz operatoru secin.");
        System.out.println("+  -   *   /");
        Scanner sc = new Scanner(System.in);
        selection = sc.next().charAt(0);
        return selection;
    }

}
