package com.problem_1_java.Service;

import org.springframework.stereotype.Service;


@Service
public class Problem1CalculatorService {

    public double calculate(double a, double b, String operation) {

        switch (operation.toLowerCase()) {
            case "add":
            case "+":
                return a + b;

            case "subtract":
            case "-":
                return a - b;

            case "multiply":
            case "*":
                return a * b;

            case "divide":
            case "/":
                if (b == 0) {
                    throw new RuntimeException("Cannot divide by zero!");
                }
                return a / b;

            default:
                throw new RuntimeException("Invalid operation!");
        }
    
}
}

