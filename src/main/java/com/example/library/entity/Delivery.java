package com.example.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "delivery")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Книга обязательна")
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @NotNull(message = "Читатель обязателен")
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "reader_id", nullable = false)
    private Reader reader;

    @NotNull(message = "Дата выдачи обязательна")
    @Column(name = "date_input", nullable = false)
    private LocalDate dateInput;

    @Column(name = "date_output")
    private LocalDate dateOutput;
}
