package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import com.example.library.repository.DeliveryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock BookRepository bookRepository;
    @Mock DeliveryRepository deliveryRepository;
    @InjectMocks BookService bookService;

    @Test
    void deleteById_noDeliveries_deletes() {
        when(deliveryRepository.existsByBookId(1L)).thenReturn(false);

        bookService.deleteById(1L);

        verify(bookRepository).deleteById(1L);
    }

    @Test
    void deleteById_withDeliveries_throws() {
        when(deliveryRepository.existsByBookId(1L)).thenReturn(true);

        assertThatThrownBy(() -> bookService.deleteById(1L))
                .isInstanceOf(IllegalStateException.class);

        verify(bookRepository, never()).deleteById(any());
    }

    @Test
    void save_delegatesToRepository() {
        Book book = new Book();
        when(bookRepository.save(book)).thenReturn(book);

        bookService.save(book);

        verify(bookRepository).save(book);
    }
}
