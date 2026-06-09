package com.example.library.repository;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase
@ActiveProfiles("test")
class AuthorRepositoryIT {

    @Autowired AuthorRepository authorRepository;
    @Autowired BookRepository bookRepository;

    @Test
    void saveAndFind() {
        Author author = new Author(null, "Тестовый автор", "Биография");
        Author saved = authorRepository.save(author);

        assertThat(saved.getId()).isNotNull();
        assertThat(authorRepository.findById(saved.getId())).isPresent();
    }

    @Test
    void existsByAuthorId_returnsTrueWhenBookReferencesAuthor() {
        Author author = authorRepository.save(new Author(null, "Автор с книгой", null));
        Book book = new Book(null, author, "Книга", 2020, "Жанр");
        bookRepository.save(book);

        assertThat(bookRepository.existsByAuthorId(author.getId())).isTrue();
    }

    @Test
    void existsByAuthorId_returnsFalseWhenNoBooks() {
        Author author = authorRepository.save(new Author(null, "Автор без книг", null));

        assertThat(bookRepository.existsByAuthorId(author.getId())).isFalse();
    }
}
