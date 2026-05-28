package demo.hakathon.controller;

import demo.hakathon.dto.BookCreateDto;
import demo.hakathon.dto.BookResponseDto;
import demo.hakathon.dto.BookUpdateDto;
import demo.hakathon.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    @GetMapping
    public ResponseEntity<Page<BookResponseDto>> getAllBook(@RequestParam(required = false) String search,
                                                             Pageable pageable) {
        return ResponseEntity.ok(bookService.getAllBook(search, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PostMapping
    public ResponseEntity<BookResponseDto> createBook(@Valid @RequestBody BookCreateDto createDto) {
        return new ResponseEntity<>(bookService.createBook(createDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> updateBook(@PathVariable Long id, @Valid @RequestBody BookUpdateDto updateDto) {
        return ResponseEntity.ok(bookService.updateBook(id, updateDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BookResponseDto> patchBook(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(bookService.patchBook(id, updates));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    // Đang in ra client status null (check database đã đúng status)
}
