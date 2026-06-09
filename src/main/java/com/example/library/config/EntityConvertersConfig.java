package com.example.library.config;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.entity.Reader;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import com.example.library.repository.ReaderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.format.FormatterRegistry;
import org.springframework.lang.NonNull;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class EntityConvertersConfig implements WebMvcConfigurer {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final ReaderRepository readerRepository;

    @Override
    public void addFormatters(@NonNull FormatterRegistry registry) {
        registry.addConverter(new StringToAuthor());
        registry.addConverter(new StringToBook());
        registry.addConverter(new StringToReader());
    }

    private class StringToAuthor implements Converter<String, Author> {
        @Override
        public Author convert(@NonNull String source) {
            if (source.isBlank()) return null;
            return authorRepository.findById(Long.valueOf(source)).orElse(null);
        }
    }

    private class StringToBook implements Converter<String, Book> {
        @Override
        public Book convert(@NonNull String source) {
            if (source.isBlank()) return null;
            return bookRepository.findById(Long.valueOf(source)).orElse(null);
        }
    }

    private class StringToReader implements Converter<String, Reader> {
        @Override
        public Reader convert(@NonNull String source) {
            if (source.isBlank()) return null;
            return readerRepository.findById(Long.valueOf(source)).orElse(null);
        }
    }
}
