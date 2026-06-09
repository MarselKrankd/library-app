package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import com.example.library.repository.DeliveryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final DeliveryRepository deliveryRepository;

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Книга не найдена: " + id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deleteById(Long id) {
        if (deliveryRepository.existsByBookId(id)) {
            throw new IllegalStateException("Нельзя удалить книгу: есть записи о выдаче");
        }
        bookRepository.deleteById(id);
    }
}
