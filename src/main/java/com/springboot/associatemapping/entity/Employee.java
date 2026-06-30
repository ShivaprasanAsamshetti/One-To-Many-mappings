package com.springboot.associatemapping.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@NoArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int employeeId;
    private String employeName;
    private String gender;
    private long mobileNumber;      

    @OneToMany(mappedBy = "employee",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    List<EmployeeAddress> employeeAddressList;

}

//cascade means what we do on the parent there child also reflected
//fetchType.EAGER means if we use this one query with join will be executed if not or we keep FetchType lazy then  two query will be executed
//by above fetchType we can see diff in query construction.