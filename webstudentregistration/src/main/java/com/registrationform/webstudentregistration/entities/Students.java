package com.registrationform.webstudentregistration.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Table(name="web_student_reg")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Students {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="Student_Id")
    private Integer studentId;

    @Column(name="Student_Name", nullable = false)
    private String studentName;

    @Column(name="Admission_No", nullable = false)
    private long admissionNumber;

    @Column(name = "Roll_No", nullable = false, unique = true)
    private int rollNumber;

    @Column(name="Class", nullable = false)
    private String className;

    @Column(name="Section", nullable = false)
    private char section;

    @Column(name="Father_Name", nullable = false)
    private String fatherName;

    @Column(name="Mother_Name", nullable = false)
    private String motherName;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @DateTimeFormat(pattern = "dd-MM-yyyy")
    @JsonFormat(pattern = "dd-MM-yyyy")
    private Date dateOfBirth;

    @Column(name="Mobile_No", nullable = false)
    private String mobileNumber;

    @Lob
    private byte[] photo;

    @Column(name="address", nullable = false)
    private String address;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Temporal(TemporalType.DATE)
    private Date added_time = new Date();
    @PrePersist
    protected void onCreate() {
        this.added_time = new Date();
    }
}
