package com.example.paddy.entity;
import jakarta.persistence.*;
@Entity
public class PaddyDisease {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name, symptoms, solution;
    public PaddyDisease() {}
    public PaddyDisease(String name, String symptoms, String solution) {
        this.name=name; this.symptoms=symptoms; this.solution=solution;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }
    public String getSolution() { return solution; }
    public void setSolution(String solution) { this.solution = solution; }
}