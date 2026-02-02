package com.example.demo.controller;

import com.example.demo.dto.request.EmployeeReqDTO;
import com.example.demo.dto.response.EmployeeResDTO;
import com.example.demo.service.EmployeeService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/employees")
@AllArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResDTO> getEmployeeById(@PathVariable UUID id) {
        EmployeeResDTO dto = employeeService.getEmployee(id);
        return ResponseEntity.ok().body(dto);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResDTO>> getEmployees() {
        List<EmployeeResDTO> dto = employeeService.getEmployees();
        return ResponseEntity.ok().body(dto);
    }

    @PostMapping
    public ResponseEntity<EmployeeResDTO> createEmployee(@Valid @RequestBody EmployeeReqDTO employeeDTO) {
        EmployeeResDTO dto = employeeService.createEmployee(employeeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResDTO> editEmployee(@PathVariable UUID id, @Valid @RequestBody EmployeeReqDTO employeeDTO) {
        EmployeeResDTO dto = employeeService.updateEmployee(id, employeeDTO);
        return ResponseEntity.ok().body(dto);
    }

    @PatchMapping("/toggle-state/{id}")
    public ResponseEntity<Void> toggleEmployeeState(@PathVariable UUID id) {
        employeeService.toggleEmployeeStatus(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable UUID id) {
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
