package com.example.library.service;

import com.example.library.entity.Delivery;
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
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @Transactional(readOnly = true)
    public List<Delivery> findAll() {
        return deliveryRepository.findAll();
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @Transactional(readOnly = true)
    public Delivery findById(Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Запись о выдаче не найдена: " + id));
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public Delivery save(Delivery delivery) {
        if (delivery.getDateOutput() != null
                && delivery.getDateOutput().isBefore(delivery.getDateInput())) {
            throw new IllegalArgumentException("Срок возврата не может быть раньше даты выдачи");
        }
        return deliveryRepository.save(delivery);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deleteById(Long id) {
        deliveryRepository.deleteById(id);
    }
}
