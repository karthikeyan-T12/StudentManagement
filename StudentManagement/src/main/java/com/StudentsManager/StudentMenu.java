package com.StudentsManager;

import java.util.Scanner;

public class StudentMenu
{
    Scanner sc = new Scanner(System.in);
    DetailManagement dm = new DetailManagement();
    public int Menu()
    {
        System.out.println("1. Add Student");
        System.out.println("2. View all Student");
        System.out.println("3. search Student");
        System.out.println("4. update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        int choice = sc.nextInt();
        switch(choice)
        {
            case 1:
                dm.AddSTudent();
                break;
            case 2:
                dm.ViewAllStudent();
                break;
            case 3:
                dm.searchStudent();
                break;
            case 4:
                dm.updateStudent();
                break;
            case 5:
                dm.deleteSTudent();
                break;
            case 6:
                break;
            default:
                System.out.println("Invalid choice");
        }
        return choice;
    }
}
