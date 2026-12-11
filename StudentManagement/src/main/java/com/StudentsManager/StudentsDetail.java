package com.StudentsManager;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class StudentsDetail
{
    @Id
    private int id;
    private String name;
    private String department;
    private int age;
    public StudentsDetail(String name,String department,int age)
    {
        this.name=name;
        this.department=department;
        this.age=age;
    }
    public StudentsDetail() {}
    public void setname(String name)
    {
        this.name = name;
    }
    public String getname()
    {
        return name;
    }
    public void setdepartment(String department)
    {
        this.department = department;
    }
    public String getdepartment()
    {
        return department;
    }
    public void setage(int age)
    {
        this.age = age;
    }
    public int getage()
    {
        return age;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return name + " " + id + " " + department + " " + age;
    }
}
