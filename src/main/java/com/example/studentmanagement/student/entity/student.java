package com.example.studentmanagement.student.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;

@Entity
@Getter
@Setter
public class student {
       @Id
       @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
       private String name;
       private String email;



}
