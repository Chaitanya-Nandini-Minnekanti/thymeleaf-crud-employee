package com.example.Thymeleaf_Spring_Webapp_crudapi.service.impl;
import com.example.Thymeleaf_Spring_Webapp_crudapi.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface EmployeeService {
    List<Employee> getAllEmployees();
    void saveEmployee(Employee employee);
    Employee getEmployeeById(long id);
    void deleteEmployeeById(long id);
    Page<Employee>findPaginated(int pageNo, int pageSize, String sortField, String sortDirection);

}
