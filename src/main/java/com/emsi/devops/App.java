package com.emsi.devops;

/**
 * Application de démonstration pour le TP Jenkins Pipeline (EMSI 5DDSIT).
 */
public class App {

    public String getGreeting() {
        return "Hello DevOps & Jenkins Pipeline!";
    }

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println("==========================================");
        System.out.println(app.getGreeting());
        System.out.println("Test calcul (2 + 3) = " + app.add(2, 3));
        System.out.println("Test calcul (4 * 5) = " + app.multiply(4, 5));
        System.out.println("==========================================");
    }
}
