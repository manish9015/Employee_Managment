package com.moonsatck.democrud.service;

import com.moonsatck.democrud.dto.EmployeeRequest;
import com.moonsatck.democrud.dto.EmployeeResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EmployeeService {



    //create
    void createEmployee(EmployeeRequest employeeRequest);

    EmployeeResponse getById(String id);



    Page<EmployeeResponse> getAllEmployee(int page, int size);

    void deleteEmployee(String id);

    EmployeeResponse updateEmployee(String id,EmployeeRequest employeeRequest);
}
