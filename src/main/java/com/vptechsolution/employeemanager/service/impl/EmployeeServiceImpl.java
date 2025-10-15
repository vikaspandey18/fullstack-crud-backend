package com.vptechsolution.employeemanager.service.impl;

import com.vptechsolution.employeemanager.dto.EmployeeDto;
import com.vptechsolution.employeemanager.entity.Employee;
import com.vptechsolution.employeemanager.exception.EmployeeAlreadyPresentException;
import com.vptechsolution.employeemanager.exception.ResourceNotFoundException;
import com.vptechsolution.employeemanager.mapper.EmployeeMapper;
import com.vptechsolution.employeemanager.repository.EmployeeRepository;
import com.vptechsolution.employeemanager.service.IEmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements IEmployeeService {

    private EmployeeRepository employeeRepository;

    @Override
    public void createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapptedToEmployee(employeeDto,new Employee());
        Optional<Employee> optionalEmployee = employeeRepository.findByEmployeeCode(employee.getEmployeeCode());

        if(optionalEmployee.isPresent()){
            throw new EmployeeAlreadyPresentException("EmployeeCode is Already Present " + employee.getEmployeeCode());
        }

        employeeRepository.save(employee);
    }

    @Override
    public List<EmployeeDto> findAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream()
                .map(emp ->EmployeeMapper.mappedToEmployeeDto(emp,new EmployeeDto()))
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDto findEmployee(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee","id",id.toString()));
        EmployeeDto employeeDto = EmployeeMapper.mappedToEmployeeDto(employee, new EmployeeDto());
        return employeeDto;
    }

    @Override
    public boolean updateEmployee(EmployeeDto employeeDto) {
        boolean isUpdated = false;

        if(employeeDto != null){
            String employeeCode = employeeDto.getEmployeeCode();

            Employee employee = employeeRepository.findByEmployeeCode(employeeCode).orElseThrow(() -> new ResourceNotFoundException("Employee","employeeCode",employeeCode));

            EmployeeMapper.mapptedToEmployee(employeeDto,employee);
            employeeRepository.save(employee);
            isUpdated = true;
        }

        return isUpdated;
    }

    @Override
    public boolean deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee", "id", id.toString()));

        employeeRepository.delete(employee);
        return true;
    }


}
