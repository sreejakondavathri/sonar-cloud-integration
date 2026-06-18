package com.example;

public class App {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        System.out.println(
            "Addition Result: "
            + calculator.add(10, 5)
        );

        BadCode badCode = new BadCode();
        badCode.demo();
    }
}