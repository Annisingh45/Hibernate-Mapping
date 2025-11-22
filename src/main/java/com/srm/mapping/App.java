package com.srm.mapping;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        Configuration cfg=new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Employee.class);
        cfg.addAnnotatedClass(Project.class);

        SessionFactory sf=cfg.buildSessionFactory();
        Session session= sf.openSession();
        Transaction transaction=session.beginTransaction();

        Employee employee1=new Employee(1,"Anni singh","23","anni@gmail.com");
        Employee employee2=new Employee(2,"Khushi singh","18","khushi@gmail.com");
        Employee employee3=new Employee(3,"Nitish singh","15","nitish@gmail.com");
        Employee employee4=new Employee(4,"Mahi","25","mahi@gmail.com");
        Employee employee5=new Employee(5,"Rohit","39","rohit@gmail.com");

        Project project1=new Project(101,"PremierPro");
        Project project2=new Project(102,"AfterEffects");



        employee1.setProject(Arrays.asList(project1, project2));
        employee2.setProject(Arrays.asList(project1));
        employee3.setProject(Arrays.asList(project1));
        employee4.setProject(Arrays.asList(project2));
        employee5.setProject(Arrays.asList(project2));

        // Set employees to projects (Inverse side)
        project1.setEmployee(Arrays.asList(employee1, employee2, employee3));
        project2.setEmployee(Arrays.asList(employee1, employee4, employee5));


        session.save(project1);
        session.save(project2);


        session.save(employee1);
        session.save(employee2);
        session.save(employee3);
        session.save(employee4);
        session.save(employee5);

        transaction.commit();
        session.close();

        System.out.println("Data Inserted Successfully!");




    }
}
