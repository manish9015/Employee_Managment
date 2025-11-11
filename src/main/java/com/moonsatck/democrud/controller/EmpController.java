package com.moonsatck.democrud.controller;

import com.moonsatck.democrud.dto.EmployeeRequest;
import com.moonsatck.democrud.dto.EmployeeResponse;
import com.moonsatck.democrud.message.Messages;
import com.moonsatck.democrud.responseapi.ResponseApi;
import com.moonsatck.democrud.serviceImpl.EmpServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;


@RestController
@RequestMapping("/emp")
public class EmpController {

    Logger logger= LoggerFactory.getLogger(EmpController.class);

    @Autowired
    private EmpServiceImpl empService;

    @GetMapping("/start")
    public String name()
    {
        logger.info("the start is calling ");
        return "the crud is going good";
    }



    @GetMapping("/all")
    public ResponseEntity<ResponseApi<Page<EmployeeResponse>>> getAllEmployee(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size)
    {
        Page<EmployeeResponse> employeeResponseList=empService.getAllEmployee(page,size);
        ResponseApi<Page<EmployeeResponse>> responseApi=ResponseApi.<Page<EmployeeResponse>>builder()
                .statusCode(HttpStatus.FOUND.value())
                .message(Messages.SUCCESS)
                .data(employeeResponseList)
                .build();
        return new ResponseEntity<>(responseApi,HttpStatus.FOUND);
    }

    @PostMapping("/post")
    public ResponseEntity<ResponseApi<EmployeeResponse>> createEmployee(@RequestBody EmployeeRequest employeeRequest)
    {
        empService.createEmployee(employeeRequest);
        ResponseApi<EmployeeResponse> responseApi =ResponseApi.<EmployeeResponse>builder()
                .statusCode(HttpStatus.CREATED.value())
                .message(Messages.SUCCESSFULLY)
                .build();
            return new ResponseEntity<>(responseApi,HttpStatus.OK);

    }

    @GetMapping("/by/{id}")
    public ResponseEntity<ResponseApi<EmployeeResponse>> getById(@PathVariable("id") String id)
    {
        EmployeeResponse employeeResponse=empService.getById(id);
        ResponseApi<EmployeeResponse> responseApi=ResponseApi.<EmployeeResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Messages.SUCCESS)
                .data( employeeResponse)
                .build();

                return new ResponseEntity<>(responseApi,HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseApi<EmployeeResponse>> updateEmployee(@PathVariable String id,@RequestBody EmployeeRequest employeeRequest)
    {
        EmployeeResponse employeeResponse=empService.updateEmployee(id,employeeRequest);
        ResponseApi<EmployeeResponse> responseApi=ResponseApi.<EmployeeResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Messages.EMPLOYEE+Messages.TAB+Messages.FOUND+Messages.TAB+
                        Messages.SUCCESSFULLY+Messages.DOT)
                .build();
        return new ResponseEntity<>(responseApi,HttpStatus.OK);

    }

//    //change alll the object
//    @PutMapping("/update/{id}")
//    public Employee updateEmp(@PathVariable long id,@RequestBody Employee employee)
//    {
//        logger.info("the update is calling");
//        return empService.updateEmployee(id,employee);
//    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseApi<String>> deleteById(@PathVariable String id)
    {
        empService.deleteEmployee(id);
        ResponseApi<String> responseApi=ResponseApi.<String>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Employee is delete with this id "+id)
                .build();
        return new ResponseEntity<>(responseApi,HttpStatus.OK);
    }
}

