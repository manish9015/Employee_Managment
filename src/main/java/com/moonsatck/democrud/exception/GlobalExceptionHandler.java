package com.moonsatck.democrud.exception;

import com.moonsatck.democrud.message.Messages;
import com.moonsatck.democrud.responseapi.ResponseApi;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFound.class)
    public ResponseEntity<ResponseApi<Object>> handleNotFoundException(EmployeeNotFound ex)
    {
            ResponseApi<Object> response=ResponseApi.builder()
                    .statusCode(HttpStatus.NOT_FOUND.value())
                    .message(ex.getMessage())
                    .data(Messages.FAIL)
                    .build();
            return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NoListFound.class)
    public ResponseEntity<ResponseApi<String>> handleNoListFound(NoListFound ex)
    {
        ResponseApi<String> responseApi=ResponseApi.<String>builder()
                .statusCode(HttpStatus.NO_CONTENT.value())
                .message(ex.getMessage())
                .data(Messages.NO+Messages.TAB+Messages.DATA+Messages.TAB+Messages.FOUND)
                .build();
                return new ResponseEntity<>(responseApi,HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<ResponseApi<String>>  handleResourceNotFound(ResourceNotFound ex)
    {
        ResponseApi<String> responseApi=ResponseApi.<String>builder()
                .statusCode(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .data(Messages.FAIL)
                .build();
            return new ResponseEntity<>(responseApi,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicateResourceFound.class)
    public ResponseEntity<ResponseApi<String>>  handleDuplicateResource(ResourceNotFound ex)
    {
        ResponseApi<String> responseApi=ResponseApi.<String>builder()
                .statusCode(HttpStatus.CONFLICT.value())
                .message(ex.getMessage())
                .data(Messages.FAIL)
                .build();
        return new ResponseEntity<>(responseApi,HttpStatus.CONFLICT);
    }
}
