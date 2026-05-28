package org.example.it211_ss13_ktdg.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.it211_ss13_ktdg.entity.Book;
import org.example.it211_ss13_ktdg.exception.BookNotFoundException;
import org.example.it211_ss13_ktdg.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {
    private final BookRepository repository;

    public List<Book> getAllBooks() {
        log.debug("Lấy tất cả sách");
        List<Book> books = repository.findAll();
        log.info("Found {} book",books.size());
        return books;
    }

    public Book getBookById(Long id) {
        log.debug("Get book by id: {}",id);
        Book book = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
        log.info("Found book with id {}",id);
        return book;
    }

    public Book createBook(Book book) {
        log.debug("Create new book: {}",book);
        Book savedBook = repository.save(book);
        log.info("Created book successfully");
        return savedBook;
    }

    public Book updateBook(Long id,Book updateBook) {
        log.debug("Update book id: {}",id);
        Book existingBook = getBookById(id);

        existingBook.setTitle(updateBook.getTitle());
        existingBook.setAuthor(updateBook.getAuthor());
        existingBook.setCategory(updateBook.getCategory());
        existingBook.setQuantity(updateBook.getQuantity());

        Book saveBook = repository.save(existingBook);
        log.info("Updated book successfully");
        return saveBook;
    }

    public Book patchBook(Long id, Map<String, Object> updates) {

        log.debug("Patch book id {}", id);

        Book existingBook = getBookById(id);

        if (updates.containsKey("title")) {
            existingBook.setTitle((String) updates.get("title"));
        }

        if (updates.containsKey("author")) {
            existingBook.setAuthor((String) updates.get("author"));
        }

        if (updates.containsKey("category")) {
            existingBook.setCategory((String) updates.get("category"));
        }

        if (updates.containsKey("quantity")) {
            existingBook.setQuantity((Integer) updates.get("quantity"));
        }

        Book savedBook = repository.save(existingBook);

        log.info("Patched book successfully");

        return savedBook;
    }

    public void deleteBook(Long id) {
        log.debug("Delete book id {}", id);
        Book book = getBookById(id);
        repository.delete(book);
        log.info("Deleted book successfully");
    }
}
