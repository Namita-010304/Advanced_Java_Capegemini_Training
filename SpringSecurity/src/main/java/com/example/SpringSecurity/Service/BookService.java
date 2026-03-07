package com.example.SpringSecurity.Service;

import com.example.SpringSecurity.Dto.BookRequest;
import com.example.SpringSecurity.Dto.BookResponse;
import com.example.SpringSecurity.Entity.Book;
import com.example.SpringSecurity.Repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final ModelMapper modelMapper;

    @PreAuthorize("hasRole('ADMIN')")
    public BookResponse addBook(BookRequest request){
        Book book = modelMapper.map(request,Book.class);
        Book saved = bookRepository.save(book);
        return modelMapper.map(saved,BookResponse.class);
    }

    @PreAuthorize("hasRole('Admin')")
    public void deleteBook(Long id){
        bookRepository.deleteById(id);
    }
    public List<BookResponse> getAllBooks(){
        return bookRepository.findAll().stream()
                .map(book -> modelMapper.map(book, BookResponse.class))
                .collect(Collectors.toList());
    }
}
