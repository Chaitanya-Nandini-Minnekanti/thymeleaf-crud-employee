package com.example.Thymeleaf_Spring_Webapp_crudapi.repository;

import com.example.Thymeleaf_Spring_Webapp_crudapi.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    //JpaRepository internally extends PagingAndSortingRepository
}
