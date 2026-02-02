package com.example.demo.dto.response;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Data
public class EmployeeResDTO {
    private UUID id;
    private String name;
    private String email;
    private boolean isActive;
}
