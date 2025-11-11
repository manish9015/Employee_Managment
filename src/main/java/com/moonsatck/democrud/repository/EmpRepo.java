package com.moonsatck.democrud.repository;

import com.moonsatck.democrud.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmpRepo extends JpaRepository<Employee,String> {

     Optional<Employee> findByEmail(String Email);
}
