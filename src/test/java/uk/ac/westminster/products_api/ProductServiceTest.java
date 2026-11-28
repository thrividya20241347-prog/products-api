
package uk.ac.westminster.products_api;

import uk.ac.westminster.products_api.repository.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    private final Product ebook =
            new DigitalProduct(
                    1L, "E-book", 9.99, "/dl/1", 4.2
            );

    private final Product keyboard =
            new PhysicalProduct(
                    2L, "Keyboard", 49.99, 0.8,
                    "45 x 15 x 4 cm"
            );

    // Activity 2 - Return all products
    @Test
    void shouldReturnAllProducts() {

        when(repository.findAll())
                .thenReturn(List.of(ebook, keyboard));

        List<Product> result = service.getAllProducts();

        assertEquals(2, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    // Activity 2 - Find product by ID
    @Test
    void shouldReturnProductById() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(ebook));

        Product result = service.getProductById(1L);

        assertEquals("E-book", result.getName());
        assertEquals(9.99, result.getPrice(), 0.001);
    }

    // Activity 2 - Product not found
    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ProductNotFoundException.class,
                () -> service.getProductById(99L)
        );
    }

    // Activity 3 - Save a product
    @Test
    void shouldSaveNewProduct() {

        Product notes = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        when(repository.save(notes))
                .thenReturn(notes);

        Product result = service.addProduct(notes);

        verify(repository).save(notes);
        assertEquals("Course notes", result.getName());
    }

    // Activity 3 - Delete existing product
    @Test
    void shouldDeleteProductWhenFound() {

        when(repository.findById(1L))
                .thenReturn(Optional.of(ebook));

        service.deleteProduct(1L);

        verify(repository).delete(1L);
    }

    // Activity 3 - Missing product cannot be deleted
    @Test
    void shouldNotDeleteWhenProductMissing() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ProductNotFoundException.class,
                () -> service.deleteProduct(99L)
        );

        verify(repository, never()).delete(any());
    }

    // Additional test - Polymorphic summaries
    @Test
    void shouldReturnAllSummaries() {

        when(repository.findAll())
                .thenReturn(List.of(ebook, keyboard));

        List<String> result = service.getAllSummaries();

        assertEquals(2, result.size());
        assertEquals(ebook.getSummary(), result.get(0));
        assertEquals(keyboard.getSummary(), result.get(1));
    }
}
