package com.registrationform.webstudentregistration.service;

import com.registrationform.webstudentregistration.entities.Students;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.registrationform.webstudentregistration.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    //add Student
    public boolean studentRegistration(Students std) {
        try {
            this.studentRepository.save(std);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    //fetch AllStudent data
    public Students fetchAllStudents(int id) throws Exception {
        try {
            return this.studentRepository.findById(id).orElse(null);
        } catch(Exception e) {
           throw new Exception("Failed to fetch all students", e);
        }
    }

    //update Student
    public Students upadateStudentById(Students std, int id) throws Exception {
        if (!studentRepository.existsById(id)) {
            throw new Exception("Student not found by id " + id);
        }
        try {
            return this.studentRepository.save(std);
        } catch (Exception e) {
            throw new Exception("Failed to update student id " + id, e);
        }
    }

    //delete Student
    public void deleteStudentById(int id) throws Exception {
        if (!studentRepository.existsById(id)) {
            throw new Exception("Student Not found by id " + id);
        }
        try {
            this.studentRepository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Failed to delete Student id " + id);
        }
    }
}
