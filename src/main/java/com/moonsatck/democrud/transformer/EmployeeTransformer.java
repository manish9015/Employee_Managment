package com.moonsatck.democrud.transformer;

import com.moonsatck.democrud.Entity.Employee;
import com.moonsatck.democrud.dto.EmployeeRequest;
import com.moonsatck.democrud.dto.EmployeeResponse;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeTransformer {
    public  static Employee toEntity(EmployeeRequest request){
        Employee emp=new Employee();
        emp.setName(request.getName());
        emp.setEmail(request.getEmail());
        emp.setPassword(request.getPassword());
        return emp;
    }

    public static EmployeeResponse toResponse(Employee emp)
    {
        EmployeeResponse response=new EmployeeResponse();
        response.setId(emp.getId());
        response.setName(emp.getName());
        response.setEmail(emp.getEmail());
        response.setPassword(emp.getPassword());
        return response;
    }

    public static List<EmployeeResponse> toResponseList(List<Employee> employees)
    {
        return employees.stream()
                .map(EmployeeTransformer::toResponse)
                .collect(Collectors.toList());
    }
}

