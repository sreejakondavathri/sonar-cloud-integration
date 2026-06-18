package com.example;

public class BadCode {

    public void demo() {
        String password = "admin123";

        try {
            int x = 10 / 0;
        } catch (Exception e) {
           
        }

        if (password != null && !password.isEmpty() && password.startsWith("a")) {
            System.out.println(password);
        }
    }
}
