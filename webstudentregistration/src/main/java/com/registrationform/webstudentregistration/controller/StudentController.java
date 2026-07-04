package com.registrationform.webstudentregistration.controller;

import com.registrationform.webstudentregistration.entities.Students;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.registrationform.webstudentregistration.service.StudentService;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/regPage")
    public String openRegPage(Model model) {
        model.addAttribute("students", new Students());
        return "AddStudent";
    }

    @GetMapping("/updatePage")
    public String openUpdatePage(Model model) {
        model.addAttribute("updateStd", new Students());
        return "UpdateStudent";
    }

    @GetMapping("/fetchStudentPage")
    public String openSearchPage(Model model) {
        model.addAttribute("fetchStd", new Students());
        return "FetchAllStudents";
    }

    @GetMapping("/deletePage")
    public String openDeletePage(Model model) {
        model.addAttribute("deleteStd", new Students());
        return "DeleteStudent";
    }

//====================================================================================================================

    // add Student
    @PostMapping("/regForm")
    public ResponseEntity<String> submitRegForm(@ModelAttribute("students") Students students) {
        boolean result = this.studentService.studentRegistration(students);
        if (!result) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Student Registration Failed!");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body("Student Registration Successfully!");
    }

    //update Student
    @PostMapping("/updateForm")
    public ResponseEntity<String> updateStudentForm(@ModelAttribute("students") Students updateStd) {
        try {
            this.studentService.upadateStudentById(updateStd, updateStd.getStudentId());
            return ResponseEntity.status(HttpStatus.OK).body("Student Update Successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student Update Failed!");
        }
    }

    //delete Student
    @PostMapping("/deleteForm")
    public ResponseEntity<String> deleteStudentForm(@RequestParam("deleteId") int deleteId) {
        try {
            this.studentService.deleteStudentById(deleteId);
            return ResponseEntity.status(HttpStatus.OK).body("Student Delete Successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student Delete failed!");
        }
    }

    //fetch Student data
    @GetMapping("/fetchStdForm")
    public ResponseEntity<Students> fetchAllStudentsForm(@RequestParam("fetchId") int fetchId) {
        try {
            Students fetchStd = this.studentService.fetchAllStudents(fetchId);
            return ResponseEntity.status(HttpStatus.FOUND).body(fetchStd);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
