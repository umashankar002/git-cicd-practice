
package com.practice;

public class Main {

    public static void main(String[] args) {

        LoginService loginService = new LoginService();

        boolean result = loginService.login("admin", "admin123");

        System.out.println("================================");
        System.out.println("   Git CI/CD Practice Project");
        System.out.println("================================");
        System.out.println("Login successful: " + result);
        System.out.println("Application is running!");
    }
}
