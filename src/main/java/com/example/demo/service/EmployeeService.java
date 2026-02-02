package com.example.demo.service;

import com.example.demo.dto.request.EmployeeReqDTO;
import com.example.demo.dto.response.EmployeeResDTO;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public List<EmployeeResDTO> getEmployees() {
        return employeeRepository.findAll().stream()
                .map(employee -> modelMapper.map(employee, EmployeeResDTO.class))
                .toList();
    }

    public EmployeeResDTO getEmployee(UUID id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        return modelMapper.map(employee, EmployeeResDTO.class);
    }

    public EmployeeResDTO createEmployee(EmployeeReqDTO reqEmpDto) {
        Employee employee = modelMapper.map(reqEmpDto, Employee.class);
        employeeRepository.save(employee);
        return modelMapper.map(employee, EmployeeResDTO.class);
    }

    public EmployeeResDTO updateEmployee(UUID id, EmployeeReqDTO reqEmpDto) {
        Optional<Employee> optionalExistingEmployee = employeeRepository.findById(id);
        if (optionalExistingEmployee.isPresent()) {
            Employee existingEmployee = optionalExistingEmployee.get();
            existingEmployee.update(
                    reqEmpDto.getName(),
                    reqEmpDto.getEmail(),
                    reqEmpDto.getPassword()
            );
            employeeRepository.save(existingEmployee);
            return modelMapper.map(existingEmployee, EmployeeResDTO.class);
        }
        return modelMapper.map(reqEmpDto, EmployeeResDTO.class);
    }

    public void toggleEmployeeStatus(UUID id) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isPresent()) {
            Employee employee = optionalEmployee.get();
            employee.toggleStatus();
            employeeRepository.save(employee);
        }
    }

    public void deleteEmployee(UUID id) {
        employeeRepository.deleteById(id);
    }
}
