package com.example.library.repository;

import com.example.library.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    boolean existsByBookId(Long bookId);
    boolean existsByReaderId(Long readerId);
}
