package com.example.SpringSecurity.Controller;

import com.example.SpringSecurity.Dto.BookRequest;
import com.example.SpringSecurity.Dto.BookResponse;
import com.example.SpringSecurity.Service.BookService;
import lombok.RequiredArgsConstructor;
import org.springdoc.webmvc.core.service.RequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    private final RequestService requestService;

    @GetMapping
    public ResponseEntity<List<BookResponse>>getAllBooks(){
        return ResponseEntity.ok(bookService.getAllBooks());
    }
    @PostMapping
    public ResponseEntity<BookResponse> addBook(@RequestBody BookRequest request){
        return ResponseEntity.ok(bookService.addBook(request));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.ok().build();
    }


}
