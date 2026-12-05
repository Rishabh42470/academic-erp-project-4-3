package com.academic.erp.config;
import com.academic.erp.entity.*;
import com.academic.erp.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;
import java.time.LocalDate;
@Configuration
public class DemoData {
 @Bean CommandLineRunner seed(EmployeeRepository employees,SalaryPaymentRepository payments,PasswordEncoder encoder){
  return args->{
   if(employees.findByEmail("employee@erp.com").isPresent()) return;
   Employee e=new Employee(); e.setEmployeeId("EMP1001");e.setName("Demo Employee");e.setEmail("employee@erp.com");e.setPassword(encoder.encode("Password@123"));e.setDepartment("Computer Science");e.setDesignation("Assistant Professor");employees.save(e);
   int[][] months={{11,2026},{10,2026},{9,2026},{8,2026},{7,2026}};
   for(int[] m:months){SalaryPayment p=new SalaryPayment();p.setEmployee(e);p.setMonth(m[0]);p.setYear(m[1]);p.setBasicSalary(new BigDecimal("45000.00"));p.setAllowances(new BigDecimal("25000.00"));p.setDeductions(new BigDecimal("5000.00"));p.setNetSalary(new BigDecimal("65000.00"));p.setPaymentDate(LocalDate.of(m[1],m[0],28));p.setPaymentStatus("PAID");payments.save(p);}
  };
 }
}
