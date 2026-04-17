package com.homework.module2.Springboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jdk.jfr.Enabled;

import java.time.Instant;

@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Title Cannot be blank")
    String title;
    @AssertTrue(message = "Department must be active")
    Boolean isActive;
    @PastOrPresent
    Instant craetedAt;

    public Department(Long id, String title, Boolean isActive, Instant craetedAt) {
        this.id = id;
        this.title = title;
        this.isActive = isActive;
        this.craetedAt = craetedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Instant getCraetedAt() {
        return craetedAt;
    }

    public void setCraetedAt(Instant craetedAt) {
        this.craetedAt = craetedAt;
    }
}
