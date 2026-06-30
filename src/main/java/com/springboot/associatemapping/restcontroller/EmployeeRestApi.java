package com.springboot.associatemapping.restcontroller;

import com.springboot.associatemapping.apiresponse.ApiResponse;
import com.springboot.associatemapping.entity.Employee;
import com.springboot.associatemapping.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Employeeapi")
public class EmployeeRestApi {
    @Autowired
    EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse> insertEmployee(@RequestBody Employee employee){
        Employee employee1=employeeService.saveEmployee(employee);
        ApiResponse<Employee> apiResponse=new ApiResponse<>();
        apiResponse.setStatus(201);
        apiResponse.setMessage("insertion successfull");
        apiResponse.setData(employee1);

        return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getEmployeeById(@PathVariable Integer id){
        Employee employee1=employeeService.getEmployeeId(id);
        ApiResponse<Employee> apiResponse=new ApiResponse<>();
        apiResponse.setStatus(200);
        apiResponse.setMessage("retrieval successfull");
        apiResponse.setData(employee1);

        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<List<Employee>>> getEmployees(){
       List<Employee> employees=employeeService.getAllEmployees();
        ApiResponse<List<Employee>> apiResponse=new ApiResponse<>();
        apiResponse.setStatus(200);
        apiResponse.setMessage("All employees retrieval successfull");
        apiResponse.setData(employees);

        return new ResponseEntity<>(apiResponse,HttpStatus.OK);
    }




}
