package com.vptechsolution.employeemanager.controller;

import com.vptechsolution.employeemanager.constant.EmployeeConstant;
import com.vptechsolution.employeemanager.dto.EmployeeDto;
import com.vptechsolution.employeemanager.dto.ResponseDto;
import com.vptechsolution.employeemanager.service.IEmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api",produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
public class EmployeeController {

    private IEmployeeService iEmployeeService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createEmployee(@RequestBody EmployeeDto employeeDto){
        iEmployeeService.createEmployee(employeeDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(EmployeeConstant.CREATE_CODE,EmployeeConstant.CREATE_MSG));
    }

    // return single employee
    @GetMapping("/fetch")
    public ResponseEntity<EmployeeDto> fetchEmployee(@RequestParam Long id){
        EmployeeDto employeeDto = iEmployeeService.findEmployee(id);
        return ResponseEntity.status(HttpStatus.OK).body(employeeDto);
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<EmployeeDto>> fetchAllEmployee(){
        List<EmployeeDto> employeeDto = iEmployeeService.findAllEmployee();
        return ResponseEntity.status(HttpStatus.OK).body(employeeDto);
    }

    @PutMapping("/updateEmployee")
    public ResponseEntity<ResponseDto> updateEmployee(@RequestBody EmployeeDto employeeDto){
        boolean isUpdated = iEmployeeService.updateEmployee(employeeDto);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ResponseDto("200","Updated successfully"));
        }else{
            return ResponseEntity.status(404).body(new ResponseDto("404","Failed To Update"));
        }
    }

    @DeleteMapping("/deleteEmployee")
    public ResponseEntity<ResponseDto> deleteEmployee(@RequestParam Long employeeId){
        boolean isDeleted = iEmployeeService.deleteEmployee(employeeId);
        if(isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto("200","Delete Successfully"));
        }else {
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto("417", "Failed to Delete"));
        }
    }


}
