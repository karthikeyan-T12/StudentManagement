package com.StudentsManager;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DetailManagement
{
    Scanner sc = new Scanner(System.in);
    SessionFactory sf = new Configuration()
            .configure()
            .buildSessionFactory();
    public void AddSTudent()
    {
        StudentsDetail SD1 = new StudentsDetail();
        System.out.println("Enter Student ID:");
        SD1.setId(sc.nextInt());
        sc.nextLine();

        System.out.println("enter the name of the student you want to add");
        SD1.setname(sc.nextLine());

        System.out.println("enter the age of the student you want to add");
        SD1.setage(sc.nextInt());
        sc.nextLine();

        System.out.println("enter the department of the student you want to add");
        SD1.setdepartment(sc.nextLine());


        Session S1 = sf.openSession();
        Transaction T1 = S1.beginTransaction();

        S1.persist(SD1);
        System.out.println("========================================");
        System.out.println("Student added successfully");
        System.out.println("========================================");
        T1.commit();
        S1.close();
    }
    public void ViewAllStudent()
    {
        Session S2 = sf.openSession();
        List<StudentsDetail> Stlist = S2.createQuery("FROM StudentsDetail", StudentsDetail.class)
                .getResultList();
        if(Stlist.isEmpty())
        {
            System.out.println("no student found");
        }
        else
        {
            System.out.println("========================================");
            for(StudentsDetail SD : Stlist)
            {
                System.out.println(SD);
            }
            System.out.println("========================================");
        }
        S2.close();
    }
    public void searchStudent()
    {
        System.out.println("enter the student ID:");
        int id = sc.nextInt();
        Session S3 = sf.openSession();
        StudentsDetail sfind = S3.find(StudentsDetail.class, id);
        if(sfind == null)
        {
            System.out.println("student not found");
        }
        else
        {
            System.out.println("========================================");
            System.out.println(sfind);
            System.out.println("========================================");
        }
        S3.close();
    }
    public void updateStudent()
    {
        System.out.println("Enter Student ID you want to update:");
        int id = sc.nextInt();
        sc.nextLine();

        Session S4 = sf.openSession();
        Transaction transaction = S4.beginTransaction();

        StudentsDetail student = S4.find(StudentsDetail.class, id);

        if (student == null)
        {
            System.out.println("Student not found");
        }
        else
        {
            System.out.println("Enter new name:");
            student.setname(sc.nextLine());

            System.out.println("Enter new age:");
            student.setage(sc.nextInt());
            sc.nextLine();

            System.out.println("Enter new department:");
            student.setdepartment(sc.nextLine());

            transaction.commit();

            System.out.println("Student updated successfully");
        }

        S4.close();
    }
    public void deleteSTudent()
    {
        System.out.println("Please enter Student ID you want to delete");
        int id = sc.nextInt();
        Session S4 = sf.openSession();
        Transaction T4 = S4.beginTransaction();
        StudentsDetail sremove = S4.find(StudentsDetail.class, id);
        if(sremove == null)
        {
            System.out.println("========================================");
            System.out.println("student not found");
            System.out.println("========================================");
        }
        else
        {
            S4.remove(sremove);
            T4.commit();
            System.out.println("========================================");
            System.out.println("student deleted");
            System.out.println("========================================");
        }
        S4.close();
    }
}
