package com.vptechsolution.employeemanager.mapper;

import com.vptechsolution.employeemanager.dto.EmployeeDto;
import com.vptechsolution.employeemanager.entity.Employee;

public class EmployeeMapper {
    public static EmployeeDto mappedToEmployeeDto(Employee employee, EmployeeDto employeeDto){
        employeeDto.setId(employee.getId());
        employeeDto.setName(employee.getName());
        employeeDto.setEmail(employee.getEmail());
        employeeDto.setJobTitle(employee.getJobTitle());
        employeeDto.setPhone(employee.getPhone());
        employeeDto.setImageUrl(employee.getImageUrl());
        employeeDto.setEmployeeCode(employee.getEmployeeCode());
        return employeeDto;
    }


    public static Employee mapptedToEmployee(EmployeeDto employeeDto, Employee employee){
        employee.setId(employeeDto.getId());
        employee.setName(employeeDto.getName());
        employee.setEmail(employeeDto.getEmail());
        employee.setJobTitle(employeeDto.getJobTitle());
        employee.setPhone(employeeDto.getPhone());
        employee.setImageUrl(employeeDto.getImageUrl());
        employee.setEmployeeCode(employeeDto.getEmployeeCode());
        return employee;
    }
}
