package com.example.library.service;

import com.example.library.entity.Book;
import com.example.library.entity.Delivery;
import com.example.library.entity.Reader;
import com.example.library.repository.DeliveryRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeliveryServiceTest {

    @Mock DeliveryRepository deliveryRepository;
    @InjectMocks DeliveryService deliveryService;

    @Test
    void save_validDates_succeeds() {
        Delivery delivery = new Delivery(null, new Book(), new Reader(),
                LocalDate.of(2026, 1, 1), LocalDate.of(2026, 2, 1));
        when(deliveryRepository.save(delivery)).thenReturn(delivery);

        Delivery saved = deliveryService.save(delivery);

        assertThat(saved).isEqualTo(delivery);
    }

    @Test
    void save_nullDateOutput_succeeds() {
        Delivery delivery = new Delivery(null, new Book(), new Reader(),
                LocalDate.now(), null);
        when(deliveryRepository.save(delivery)).thenReturn(delivery);

        Delivery saved = deliveryService.save(delivery);

        assertThat(saved.getDateOutput()).isNull();
    }

    @Test
    void save_dateOutputBeforeInput_throws() {
        Delivery delivery = new Delivery(null, new Book(), new Reader(),
                LocalDate.of(2026, 2, 1), LocalDate.of(2026, 1, 1));

        assertThatThrownBy(() -> deliveryService.save(delivery))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Срок возврата");

        org.mockito.Mockito.verify(deliveryRepository, never()).save(any());
    }
}
