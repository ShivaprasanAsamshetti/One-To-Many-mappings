package com.springboot.associatemapping.service;

import com.springboot.associatemapping.entity.Employee;
import com.springboot.associatemapping.entity.EmployeeAddress;
import com.springboot.associatemapping.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository empRepo;

    public Employee saveEmployee(Employee employee){

        List<EmployeeAddress> employeeAddress=employee.getEmployeeAddressList();

        for(EmployeeAddress employeeAddress1:employeeAddress){
            employeeAddress1.setEmployee(employee);//in the address field we are setting employee means for particular 2,3,4 address with employee id as 1
        }
        log.info("employee is saved successfully");
        return empRepo.save(employee);

    }

    public Employee getEmployeeId(Integer id){
        Employee employee=empRepo.findById(id).orElseThrow();
        log.info("we fetched employee with employeeid successfully");
        return employee;
    }

    public List<Employee> getAllEmployees(){
        List<Employee> employees=empRepo.findAll();
        log.info("we fetched all employee successfully");
        return employees;
    }


}
