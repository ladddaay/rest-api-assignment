package com.example.demo.service;

import com.example.demo.dto.BookDTO;
import com.example.demo.dto.response.EmployeeResDTO;
import com.example.demo.model.Book;
import com.example.demo.model.Employee;
import com.example.demo.repository.BookRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final ModelMapper modelMapper;

    public BookDTO createBook(BookDTO dto) {
        Book book = modelMapper.map(dto, Book.class);
        bookRepository.save(book);
        System.out.println(modelMapper.map(book, BookDTO.class));
        return modelMapper.map(book, BookDTO.class);
    }

    public BookDTO updateBook(UUID id, BookDTO dto) {
        Optional<Book> optionalExistingBook = bookRepository.findById(id);
        if (optionalExistingBook.isPresent()) {
            Book existingBook = optionalExistingBook.get();
            existingBook.update(dto.getName());
            bookRepository.save(existingBook);
            return modelMapper.map(existingBook, BookDTO.class);
        }
        return modelMapper.map(dto, BookDTO.class);
    }
}
