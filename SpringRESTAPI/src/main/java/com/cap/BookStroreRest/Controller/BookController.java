package com.cap.BookStroreRest.Controller;

import com.cap.BookStroreRest.DataTransferObject.BookDto;
import com.cap.BookStroreRest.DataTransferObject.PageResponse;
import com.cap.BookStroreRest.Service.BookService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;

@RestController
@RequestMapping("api/book")
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping("/addBook")
    public ResponseEntity<BookDto> createBook(@RequestBody @Valid BookDto bookDto){
        BookDto createBook = bookService.createBook(bookDto);
        return ResponseEntity.ok(createBook);
    }
    //GET Book BY ID
    @GetMapping("/getBook/{id}")
    public ResponseEntity<BookDto> getBookById(@PathVariable Long id){
        BookDto bookDto =  bookService.getBookById(id);
        return ResponseEntity.ok(bookDto);
    }


    @PutMapping("/updateBook/{id}")
    public ResponseEntity<BookDto> updateBook(@PathVariable Long id, @Valid @RequestBody
    BookDto bookDto){
        BookDto updatedBook =  bookService.updateBookbyId(id, bookDto);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<BookDto>  deleteBooj(@PathVariable Long id){
        BookDto deletedBook = bookService.deleteById(id);
        return ResponseEntity.ok(deletedBook);
    }
    @GetMapping
    public ResponseEntity<PageResponse<BookDto>> getBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5")int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc")String direction){
        PageResponse<BookDto> books = bookService.getBooks(page, size, sortBy, direction);
        return ResponseEntity.ok(books);
    }
}

