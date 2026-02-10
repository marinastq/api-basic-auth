package br.com.marinas.basic_auth.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String stack;

    @Column(nullable = false)
    private String yearsExperience;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStack() {
        return stack;
    }

    public String getYearsExperience() {
        return yearsExperience;
    }

    public Student(){

    }

    public Student(String name, String stack, String yearsExperience) {
        this.name = name;
        this.stack = stack;
        this.yearsExperience = yearsExperience;
    }
}
