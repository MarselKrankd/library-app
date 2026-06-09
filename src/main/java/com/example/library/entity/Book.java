package com.example.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "book")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Автор обязателен")
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    @NotBlank(message = "Название обязательно")
    @Size(max = 250)
    @Column(name = "title", nullable = false, length = 250)
    private String title;

    @Min(value = 0, message = "Год не может быть отрицательным")
    @Column(name = "year_published")
    private Integer year;

    @Size(max = 100)
    @Column(name = "genre", length = 100)
    private String genre;
}
