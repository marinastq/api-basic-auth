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

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStack(String stack) {
        this.stack = stack;
    }

    public void setYearsExperience(String yearsExperience) {
        this.yearsExperience = yearsExperience;
    }
}
