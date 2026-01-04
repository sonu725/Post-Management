package com.spring.clients;


import com.spring.dtos.EmployeeDto;
import com.spring.exceptionHandler.ApiResponse;

import java.util.List;

public interface EmployeeClient {

   List<EmployeeDto> getAllEmployee();

   EmployeeDto getEmpById(Long empId);

   EmployeeDto CreateNewEmp(EmployeeDto employeeDto);
}
