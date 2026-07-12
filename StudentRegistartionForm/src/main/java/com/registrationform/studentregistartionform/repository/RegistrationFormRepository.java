package com.registrationform.studentregistartionform.repository;

import com.registrationform.studentregistartionform.entity.RegistrationForm;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistrationFormRepository extends CrudRepository<RegistrationForm, Integer> {
}
