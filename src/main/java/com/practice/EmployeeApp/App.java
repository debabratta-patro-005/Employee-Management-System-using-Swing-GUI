package com.practice.EmployeeApp;

public class App {
    public static void main(String[] args) {
        try {
            Class<?> cls = Class.forName("com.practice.EmployeeApp.EmployeeManagementApp");
            java.lang.reflect.Method m = cls.getMethod("main", String[].class);
            m.invoke(null, (Object) args);
        } catch (Exception e) {
            e.printStackTrace();
            // fallback: print a message
            System.out.println("Failed to launch GUI. Run EmployeeManagementApp directly in IDE.");
        }
    }
}