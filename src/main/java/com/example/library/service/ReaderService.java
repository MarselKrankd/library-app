package com.example.library.service;

import com.example.library.entity.Reader;
import com.example.library.repository.DeliveryRepository;
import com.example.library.repository.ReaderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional
public class ReaderService {

    private final ReaderRepository readerRepository;
    private final DeliveryRepository deliveryRepository;

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @Transactional(readOnly = true)
    public List<Reader> findAll() {
        return readerRepository.findAll();
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @Transactional(readOnly = true)
    public Reader findById(Long id) {
        return readerRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Читатель не найден: " + id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    public Reader save(Reader reader) {
        return readerRepository.save(reader);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deleteById(Long id) {
        if (deliveryRepository.existsByReaderId(id)) {
            throw new IllegalStateException("Нельзя удалить читателя: есть записи о выдаче");
        }
        readerRepository.deleteById(id);
    }
}
