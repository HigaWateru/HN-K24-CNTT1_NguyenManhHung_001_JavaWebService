package demo.hakathon.service;

import demo.hakathon.common._enum.Status;
import demo.hakathon.dto.BookCreateDto;
import demo.hakathon.dto.BookResponseDto;
import demo.hakathon.dto.BookUpdateDto;
import demo.hakathon.entity.Book;
import demo.hakathon.exception.NotFoundException;
import demo.hakathon.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public Page<BookResponseDto> getAllBook(String search, Pageable pageable) {
        return bookRepository.searchBook(search, pageable).map(this::mapToResponseDto);
    }

    public BookResponseDto getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .filter(b -> b.getIsDeleted() == null || !b.getIsDeleted())
                .orElseThrow(() -> new NotFoundException("Medication not found with id: " + id));
        return mapToResponseDto(book);
    }

    @Transactional
    public BookResponseDto createBook(BookCreateDto createDto) {
        Book book = Book.builder().title(createDto.getTitle()).author(createDto.getAuthor())
                .price(createDto.getPrice()).status(Status.AVAILABLE).isDeleted(false).build();
        return mapToResponseDto(bookRepository.save(book));
    }

    @Transactional
    public BookResponseDto updateBook(Long id, BookUpdateDto updateDto) {
        Book book = bookRepository.findById(id)
                .filter(b -> b.getIsDeleted() == null || !b.getIsDeleted())
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));

        book.setTitle(updateDto.getTitle());
        book.setAuthor(updateDto.getAuthor());
        book.setPrice(updateDto.getPrice());
        book.setStatus(updateDto.getStatus());

        return mapToResponseDto(bookRepository.save(book));
    }

    @Transactional
    public BookResponseDto patchBook(Long id, Map<String, Object> updates) {
        Book book = bookRepository.findById(id)
                .filter(b -> b.getIsDeleted() == null || !b.getIsDeleted())
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));

        if (updates.containsKey("title")) book.setTitle((String) updates.get("title"));
        if (updates.containsKey("author")) book.setAuthor((String) updates.get("author"));
        if (updates.containsKey("price")) book.setPrice(Double.valueOf(updates.get("price").toString()));
        if (updates.containsKey("status")) book.setStatus(Status.valueOf((String) updates.get("status")));

        return mapToResponseDto(bookRepository.save(book));
    }

    @Transactional
    public void deleteBook(Long id) {
        Book book = bookRepository.findById(id)
                .filter(b -> b.getIsDeleted() == null || !b.getIsDeleted())
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));

        book.setIsDeleted(true);
        bookRepository.save(book);
    }

    public BookResponseDto mapToResponseDto(Book book) {
        return BookResponseDto.builder().id(book.getId()).title(book.getTitle()).author(book.getAuthor())
                .price(book.getPrice()).build();
    }
}
