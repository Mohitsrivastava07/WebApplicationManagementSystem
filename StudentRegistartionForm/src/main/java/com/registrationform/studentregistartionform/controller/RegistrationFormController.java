package com.registrationform.studentregistartionform.controller;

import com.registrationform.studentregistartionform.entity.RegistrationForm;
import com.registrationform.studentregistartionform.service.RegistrationFormService;
import com.registrationform.studentregistartionform.service.RegistrationPdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class RegistrationFormController {

    @Autowired
    private RegistrationFormService registrationFormService;

    @Autowired
    private RegistrationPdfService registrationPdfService;

    @PostMapping("/submitForm")
    public ResponseEntity<byte[]> addStudentRegForm(@ModelAttribute("registrationForm") RegistrationForm registrationForm) {
        boolean submit = this.registrationFormService.addStudentReg(registrationForm);
        if (!submit) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Student Registration Failed!");
        }

        byte[] pdfBytes = registrationPdfService.generateReceipt(registrationForm);
        String safeName = registrationForm.getStudentName() != null
                ? registrationForm.getStudentName().replaceAll("\\s+", "_")
                : "student";
        String filename = "Registration_" + safeName + ".pdf";

        return ResponseEntity.status(HttpStatus.CREATED)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }
}