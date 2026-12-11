package com.StudentsManager;

public class Students
{
    public static void main(String[] args)
    {
        StudentMenu menu = new StudentMenu();
        int choice = 0;
        System.out.println("Welcome to the Student management system");
        System.out.println("========================================");
        while (choice != 6)
        {
            choice = menu.Menu();
        }
        System.out.println("========================================");

    }
}
