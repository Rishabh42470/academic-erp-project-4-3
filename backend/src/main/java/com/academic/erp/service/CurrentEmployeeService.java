package com.academic.erp.service;
import com.academic.erp.entity.Employee;
import com.academic.erp.repository.EmployeeRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
@Service
public class CurrentEmployeeService {
 private final EmployeeRepository employees;
 public CurrentEmployeeService(EmployeeRepository employees){this.employees=employees;}
 public Employee get(){
  String email=SecurityContextHolder.getContext().getAuthentication().getName();
  return employees.findByEmail(email).orElseThrow(()->new RuntimeException("Employee not found"));
 }
}
