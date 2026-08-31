package com.devops;

public class App {

    public static String message() {
        return "Hello from Jenkins Maven Pipeline!";
    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        System.out.println(message());
        System.out.println("Addition: " + add(10, 20));
        System.out.println("Multiplication: " + multiply(5, 4));
    }
}
