package com.example;

public class App {
    public String getMessage() {
        return "Hello from Maven CI Pipeline!";
    }
    
    public static void main(String[] args) {
        App app = new App();
        System.out.println(app.getMessage());
    }
}