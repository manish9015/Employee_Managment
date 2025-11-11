package com.moonsatck.democrud.serviceImpl;

import com.moonsatck.democrud.Entity.Employee;
import com.moonsatck.democrud.dto.EmployeeRequest;
import com.moonsatck.democrud.dto.EmployeeResponse;
import com.moonsatck.democrud.exception.DuplicateResourceFound;
import com.moonsatck.democrud.exception.EmployeeNotFound;
import com.moonsatck.democrud.message.Messages;
import com.moonsatck.democrud.repository.EmpRepo;
import com.moonsatck.democrud.service.EmployeeService;
import com.moonsatck.democrud.transformer.EmployeeTransformer;
import com.moonsatck.democrud.utils.EmployeeId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class EmpServiceImpl implements EmployeeService {

    @Autowired
    private EmpRepo empRepo;

    //create
    @Override
    public void createEmployee(EmployeeRequest employeeRequest)

    {

            Employee emp=EmployeeTransformer.toEntity(employeeRequest);
            emp.setId(EmployeeId.generateId());
             empRepo.save(emp);
    }



    //read by id
    @Override
    public EmployeeResponse getById(String id)
    {
        Employee emp= empRepo.findById(id)
                .orElseThrow(()-> new EmployeeNotFound(Messages.EMPLOYEE+Messages.TAB+
                        Messages.NOT+Messages.TAB+Messages.FOUND+Messages.DOT));
        return EmployeeTransformer.toResponse(emp);

    }

    @Override
    public Page<EmployeeResponse> getAllEmployee(int page, int size) {
        Pageable pageable= PageRequest.of(page, size);
        Page<Employee> employees=empRepo.findAll(pageable);
        if (employees==null||employees.isEmpty())
        {
            throw new EmployeeNotFound("No Employee is found ");
        }
        return  employees.map(EmployeeTransformer::toResponse);
    }

    @Override
    public void deleteEmployee(String id) {
        Employee employee=empRepo.findById(id)
                .orElseThrow(()->new EmployeeNotFound("Employee Not Found with"+id));
        empRepo.delete(employee);
    }

    @Override
    public EmployeeResponse updateEmployee(String id, EmployeeRequest employeeRequest) {
        Employee employee=empRepo.findById(id)
                .orElseThrow(()->new EmployeeNotFound("No Data Is Found With this id "));

        if(!employee.getEmail().equals(employeeRequest.getEmail()))
        {
            empRepo.findByEmail(employeeRequest.getEmail()).ifPresent(exiting->{
                throw new DuplicateResourceFound("Email Is Already Exist"+employeeRequest.getEmail());
            });
        }
        employee.setName(employeeRequest.getName());
        employee.setEmail(employeeRequest.getEmail());
        employee.setPassword(employeeRequest.getPassword());

        Employee updateEmployee=empRepo.save(employee);
        return EmployeeTransformer.toResponse(updateEmployee);

    }

    //update


}
