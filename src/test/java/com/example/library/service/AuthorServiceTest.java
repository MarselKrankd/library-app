package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock AuthorRepository authorRepository;
    @Mock BookRepository bookRepository;
    @InjectMocks AuthorService authorService;

    @Test
    void findAll_returnsAllAuthors() {
        Author a1 = new Author(1L, "Толстой", "bio");
        Author a2 = new Author(2L, "Чехов", "bio");
        when(authorRepository.findAll()).thenReturn(List.of(a1, a2));

        List<Author> result = authorService.findAll();

        assertThat(result).containsExactly(a1, a2);
    }

    @Test
    void findById_existingId_returnsAuthor() {
        Author author = new Author(1L, "Толстой", "bio");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        Author result = authorService.findById(1L);

        assertThat(result).isEqualTo(author);
    }

    @Test
    void findById_missingId_throws() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.findById(99L))
                .isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void save_persistsAuthor() {
        Author author = new Author(null, "Новый", null);
        Author saved = new Author(5L, "Новый", null);
        when(authorRepository.save(author)).thenReturn(saved);

        Author result = authorService.save(author);

        assertThat(result.getId()).isEqualTo(5L);
    }

    @Test
    void deleteById_noReferences_succeeds() {
        when(bookRepository.existsByAuthorId(1L)).thenReturn(false);

        authorService.deleteById(1L);

        verify(authorRepository).deleteById(1L);
    }

    @Test
    void deleteById_withReferences_throws() {
        when(bookRepository.existsByAuthorId(1L)).thenReturn(true);

        assertThatThrownBy(() -> authorService.deleteById(1L))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("книги");

        verify(authorRepository, never()).deleteById(any());
    }
}
