package com.library.management.service;

import com.library.management.model.Author;
import com.library.management.repository.AuthorRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AuthorService using Mockito.
 * Mocks the AuthorRepository to test business logic in isolation.
 */
@ExtendWith(MockitoExtension.class)
public class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    @Test
    @DisplayName("Test: Get all authors")
    void testGetAllAuthors() {
        Author author1 = new Author("John Doe", "john.doe@test.com", "Bio 1", "American");
        author1.setId(1L);
        Author author2 = new Author("Jane Smith", "jane@test.com", "Bio 2", "British");
        author2.setId(2L);

        when(authorRepository.findAll()).thenReturn(Arrays.asList(author1, author2));

        List<Author> result = authorService.getAllAuthors();

        assertEquals(2, result.size());
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Test: Get author by ID - found")
    void testGetAuthorById_Found() {
        Author validAuthor = new Author("John Doe", "john.doe@test.com", "Bio", "American");
        validAuthor.setId(1L);
        
        when(authorRepository.findById(1L)).thenReturn(Optional.of(validAuthor));

        Author result = authorService.getAuthorById(1L);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        verify(authorRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Test: Get author by ID - not found")
    void testGetAuthorById_NotFound() {
        when(authorRepository.findById(999L)).thenReturn(Optional.empty());

        Author result = authorService.getAuthorById(999L);

        assertNull(result);
        verify(authorRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Test: Save a new author")
    void testSaveAuthor() {
        Author validAuthor = new Author("John Doe", "john.doe@test.com", "Bio", "American");
        validAuthor.setId(1L);
        
        when(authorRepository.save(validAuthor)).thenReturn(validAuthor);

        Author result = authorService.saveAuthor(validAuthor);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        verify(authorRepository).save(validAuthor);
    }

    @Test
    @DisplayName("Test: Update an existing author")
    void testUpdateAuthor_Success() {
        Author existingAuthor = new Author("John Doe", "john.doe@test.com", "Bio", "American");
        existingAuthor.setId(1L);
        
        Author updatedDetails = new Author("John Updated", "john.updated@test.com", "Updated bio", "Canadian");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(existingAuthor));
        when(authorRepository.save(existingAuthor)).thenReturn(existingAuthor);

        Author result = authorService.updateAuthor(1L, updatedDetails);

        assertNotNull(result);
        assertEquals("John Updated", existingAuthor.getName());
        assertEquals("john.updated@test.com", existingAuthor.getEmail());
        verify(authorRepository, times(1)).findById(1L);
        verify(authorRepository).save(existingAuthor);
    }

    @Test
    @DisplayName("Test: Update author - not found")
    void testUpdateAuthor_NotFound() {
        Author validAuthor = new Author("John Doe", "john.doe@test.com", "Bio", "American");
        validAuthor.setId(1L);
        
        when(authorRepository.findById(999L)).thenReturn(Optional.empty());

        Author result = authorService.updateAuthor(999L, validAuthor);

        assertNull(result);
        verify(authorRepository, times(1)).findById(999L);
        verify(authorRepository, never()).save(validAuthor);
    }

    @Test
    @DisplayName("Test: Search authors by name")
    void testSearchAuthorsByName() {
        Author validAuthor = new Author("John Doe", "john.doe@test.com", "Bio", "American");
        validAuthor.setId(1L);
        
        when(authorRepository.findByNameContainingIgnoreCase("john")).thenReturn(List.of(validAuthor));

        List<Author> results = authorService.searchAuthorsByName("john");

        assertEquals(1, results.size());
        assertEquals("John Doe", results.get(0).getName());
        verify(authorRepository, times(1)).findByNameContainingIgnoreCase("john");
    }

    @Test
    @DisplayName("Test: Get authors by nationality")
    void testGetAuthorsByNationality() {
        Author validAuthor = new Author("John Doe", "john.doe@test.com", "Bio", "American");
        validAuthor.setId(1L);
        
        when(authorRepository.findByNationality("American")).thenReturn(List.of(validAuthor));

        List<Author> results = authorService.getAuthorsByNationality("American");

        assertEquals(1, results.size());
        assertEquals("American", results.get(0).getNationality());
        verify(authorRepository, times(1)).findByNationality("American");
    }
}
