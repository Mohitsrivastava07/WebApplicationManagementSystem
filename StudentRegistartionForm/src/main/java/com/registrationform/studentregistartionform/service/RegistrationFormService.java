package com.registrationform.studentregistartionform.service;

import com.registrationform.studentregistartionform.entity.RegistrationForm;
import com.registrationform.studentregistartionform.repository.RegistrationFormRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationFormService {

    @Autowired
    private RegistrationFormRepository registrationFormRepository;

    public boolean addStudentReg(RegistrationForm registrationForm) {
        try {
            this.registrationFormRepository.save(registrationForm);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
