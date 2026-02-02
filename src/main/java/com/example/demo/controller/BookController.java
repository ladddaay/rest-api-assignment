package com.example.demo.controller;

import com.example.demo.dto.BookDTO;
import com.example.demo.markerInterface.Create;
import com.example.demo.markerInterface.Update;
import com.example.demo.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/books")
@AllArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping
    public ResponseEntity<BookDTO> createBook(@Validated(Create.class) @RequestBody BookDTO dto) {
        BookDTO resDto = bookService.createBook(dto);
        return ResponseEntity.ok().body(resDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable UUID id, @Validated(Update.class) @RequestBody BookDTO dto) {
        BookDTO resDto = bookService.updateBook(id, dto);
        return ResponseEntity.ok().body(resDto);
    }
}
