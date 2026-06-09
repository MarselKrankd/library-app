package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @Transactional(readOnly = true)
    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @Transactional(readOnly = true)
    public Author findById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Автор не найден: " + id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    public Author save(Author author) {
        return authorRepository.save(author);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deleteById(Long id) {
        if (bookRepository.existsByAuthorId(id)) {
            throw new IllegalStateException("Нельзя удалить автора: на него ссылаются книги");
        }
        authorRepository.deleteById(id);
    }
}
