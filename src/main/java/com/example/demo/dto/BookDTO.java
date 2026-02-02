package com.example.demo.dto;

import com.example.demo.markerInterface.Create;
import com.example.demo.markerInterface.Update;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Data
@Getter
@Setter
public class BookDTO {
    @NotNull(groups = Update.class, message = "id must not be blank")
    private UUID id;
    @NotBlank(groups = {Create.class, Update.class}, message = "name must not be black")
    private String name;
}
