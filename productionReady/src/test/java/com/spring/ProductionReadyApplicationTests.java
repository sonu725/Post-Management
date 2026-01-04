package com.spring;

import com.spring.clients.EmployeeClient;
import com.spring.dtos.EmployeeDto;
import com.spring.enitiy.User;
import com.spring.service.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
class ProductionReadyApplicationTests {

	@Autowired
	private EmployeeClient employeeClient;
	@Autowired
	private JwtService jwtService;
	@Test
	void getAllEmployee() {

		List<EmployeeDto> employeeDtoList = employeeClient.getAllEmployee();
		System.out.println(employeeDtoList);
	}

	@Test
	void getEmpById(){
		EmployeeDto employeeDto = employeeClient.getEmpById(52L);
		System.out.println(employeeDto);
	}

	@Test
	void createNewEmp(){
		EmployeeDto employeeDtos = new EmployeeDto(null,"golu","gl@gmail.com",20,LocalDate.of(2025,12,1),true,"USER",5000.0);
		EmployeeDto employeeDto = employeeClient.CreateNewEmp(employeeDtos);
		System.out.println(employeeDto);
	}

	@Test
	void createToken(){

		User user = new User(4L,"sonu@gmail.com","1234");

		String token = this.jwtService.generateToken(user);
		System.out.println("Token : "+ token);

		Long id = this.jwtService.getUserId(token);
		System.out.println("UserId: " + id);
	}

}
