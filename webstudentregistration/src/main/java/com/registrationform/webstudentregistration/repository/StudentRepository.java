package com.registrationform.webstudentregistration.repository;

import com.registrationform.webstudentregistration.entities.Students;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends CrudRepository<Students, Integer> {

}
