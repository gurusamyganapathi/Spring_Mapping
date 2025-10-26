package com.example.model;

import lombok.*;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tutors")

public class Tutor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long tutorId;

    @NotBlank(message = "Name is mandatory")
    @Column(name="Tutor_Name",nullable = false)
    private String tutorName;

    @NotBlank(message = "Subject is mandatory")
    @Column(name="Tutor_Subject",nullable = false)
    private String tutorSubject;

    @Positive(message = "Salary must be greater than 0")
    @Column(name="Tutor_Salary",nullable = false)
    private double tutorSalary;


    public Long getTutorId() {
        return tutorId;
    }

    public String getTutorName() {
        return tutorName;
    }

    public String getTutorSubject() {
        return tutorSubject;
    }

    public double getTutorSalary() {
        return tutorSalary;
    }

    public void setTutorId(Long tutorId) {
        this.tutorId = tutorId;
    }

    public void setTutorName(String tutorName) {
        this.tutorName = tutorName;
    }

    public void setTutorSubject(String tutorSubject) {
        this.tutorSubject = tutorSubject;
    }

    public void setTutorSalary(double tutorSalary) {
        this.tutorSalary = tutorSalary;
    }

    @Override
    public String toString() {
        return "Tutor{" +
                "tutorId=" + tutorId +
                ", tutorName='" + tutorName + '\'' +
                ", tutorSubject='" + tutorSubject + '\'' +
                ", tutorSalary=" + tutorSalary +
                '}';
    }
}