package com.example.library.controller;

import com.example.library.entity.Author;
import com.example.library.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AuthorControllerIT {

    @Autowired MockMvc mockMvc;
    @Autowired AuthorRepository authorRepository;

    @BeforeEach
    void cleanCustom() {
        authorRepository.findAll().stream()
                .filter(a -> a.getFullName().startsWith("IT-test-"))
                .forEach(a -> authorRepository.deleteById(a.getId()));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN", "USER"})
    void createAuthor_persistsAndRedirects() throws Exception {
        mockMvc.perform(post("/authors")
                        .param("fullName", "IT-test-Новый Автор")
                        .param("biography", "Тестовая биография")
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/authors"));

        assertThat(authorRepository.findAll())
                .anySatisfy(a -> assertThat(a.getFullName()).isEqualTo("IT-test-Новый Автор"));
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN", "USER"})
    void createAuthor_validationFails_returnsForm() throws Exception {
        mockMvc.perform(post("/authors")
                        .param("fullName", "")
                        .param("biography", "")
                        .with(csrf()))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", roles = {"ADMIN", "USER"})
    void deleteAuthor_existing_succeeds() throws Exception {
        Author author = authorRepository.save(new Author(null, "IT-test-ToDelete", null));

        mockMvc.perform(post("/authors/" + author.getId() + "/delete").with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/authors"));

        assertThat(authorRepository.findById(author.getId())).isEmpty();
    }
}
