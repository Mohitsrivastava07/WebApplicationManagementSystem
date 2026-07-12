package com.registrationform.studentregistartionform.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationForm {

    @Id
    @Column(name="Registration_Id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer studentRegId;

    @Column(name="Student_Name", nullable = false)
    private String studentName;

    @Column(name="Student_Mobile_No", nullable = false)
    private String studentMobileNumber;

    @Column(name="Email_Id", nullable = false, unique = true)
    private String emailId;

    @Column(name="Student_Class", nullable = false)
    private String studentClass;

    @Enumerated(EnumType.STRING)
    @Column(name="Student_Gender", nullable = false)
    private Gender gender;

    @Column(name="Father_Name", nullable = false)
    private String fatherName;

    @Column(name="Mother_Name", nullable = false)
    private String motherName;

    @Column(name="Parent_Mobile_No", nullable = false)
    private String parentMobileNumber;

    @Enumerated(EnumType.STRING)
    @Column(name="Medium_Study", nullable = false)
    private Medium medium;

    @Enumerated(EnumType.STRING)
    @Column(name="Status_Student", nullable = false)
    private Status status;

    @Column(name="Student_Address", nullable=false)
    private String studentAddress;

    @Temporal(TemporalType.DATE)
    public Date regDate = new Date();
}