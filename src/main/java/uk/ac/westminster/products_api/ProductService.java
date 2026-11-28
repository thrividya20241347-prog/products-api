
package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.repository.ProductRepository;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    // Constructor injection
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Return all products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Return a product by ID
    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Add a new product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Delete a product
    public void deleteProduct(Long id) {
        getProductById(id);
        repository.delete(id);
    }

    // Activity 5 - Polymorphic summaries
    public List<String> getAllSummaries() {

        List<String> summaries = new ArrayList<>();

        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }

        return summaries;
    }
}
