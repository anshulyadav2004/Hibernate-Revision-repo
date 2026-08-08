package com.Hibernate.Connection;

import com.Hibernate.Entity.Employee;

import javax.persistence.*;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.metamodel.Metamodel;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("myPersistenceUnit");
        EntityManager entityManager = entityManagerFactory.createEntityManager();  /* This give us access of one connection from the connection pool that is created by the Entitymanager*/
        Employee emp = new Employee(1,"Anshul Yadav","Sikandra Rao",5000000);
        EntityTransaction transaction=entityManager.getTransaction();
        transaction.begin();
        System.out.println(emp);
        entityManager.persist(emp);
        transaction.commit();
        System.out.println(emp);




    }
}
