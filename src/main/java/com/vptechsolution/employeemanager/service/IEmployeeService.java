package com.vptechsolution.employeemanager.service;

import com.vptechsolution.employeemanager.dto.EmployeeDto;

import java.util.List;

public interface IEmployeeService {

    //create single employee
    void createEmployee(EmployeeDto employeeDto);

    //find all the employee
    List<EmployeeDto> findAllEmployee();

    //find single employee
    EmployeeDto findEmployee(Long id);

    //update the employee
    boolean updateEmployee(EmployeeDto employeeDto);

    //delete employee
    boolean deleteEmployee(Long id);


}
