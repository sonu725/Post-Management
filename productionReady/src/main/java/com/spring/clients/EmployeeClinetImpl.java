package com.spring.clients;

import com.spring.dtos.EmployeeDto;
import com.spring.exceptionHandler.ApiResponse;
import com.spring.exceptionHandler.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeClinetImpl implements EmployeeClient{

    Logger log = LoggerFactory.getLogger(EmployeeClinetImpl.class);

    private final RestClient restClient;
    @Override
    public List<EmployeeDto> getAllEmployee() {

            log.info("Entering into getAllEmployee");
        try{
            log.trace("tracing the data");
           ApiResponse<List<EmployeeDto> > empList = restClient.get()
                    .uri("Employee/getAllEmp")
                    .retrieve()
                   .onStatus(HttpStatusCode::is4xxClientError , ((request, response) -> {
                       log.error("error occured at client level {} ",new String(response.getBody().readAllBytes()));
                   }))
                    .body(new ParameterizedTypeReference<>() {
                    });
           log.info("data retrived succefully");
          // log.debug("getting all the data {} ", empList.getData() );
           return empList.getData();
        }catch (Exception e){
            log.error("getting error while retriving the data {}" ,e);
            throw new RuntimeException(e);
        }

    }

    @Override
    public EmployeeDto getEmpById(Long empId) {

        log.trace("Entry into the getEmpById");
        try {
                ApiResponse<EmployeeDto> employeeDtoApiResponse = restClient.get()
                        .uri("/Employee/getEmpById/{id}",empId)
                        .retrieve()
                        .onStatus(HttpStatusCode::is4xxClientError,((request, response) ->{
                            log.debug("error occured at 4xxclient on getEmpById");
                           log.error("4xxclient error {}",new String(response.getBody().readAllBytes()));
                        } ))
                        .body(new ParameterizedTypeReference<>() {
                        });
                log.info("data retrieve successfully");
                return employeeDtoApiResponse.getData();
        }catch (Exception e){
            log.error("error occured at runtime");
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDto CreateNewEmp(EmployeeDto employeeDto) {
    log.trace("Entering into the createNewEmp");
        try {

            ApiResponse<EmployeeDto> createEmp = restClient.post().uri("/Employee/createEmp").body(employeeDto)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError ,(request, response) ->{
                        log.debug("error occured at 4xx clinet under createNewEmp");
                        log.error("Error occured at 4xx client side {}", new String(response.getBody().readAllBytes()));
                        throw new ResourceNotFoundException("Could not create the new Employee");
                    })
                    .body(new ParameterizedTypeReference<>(){
                    });
            log.trace("successfully created new employee {}", createEmp.getData());
            return createEmp.getData();
        }catch (Exception e){
            log.error("Error occured at runtime exception");
            throw new RuntimeException(e);
        }
    }
}
