package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.Product;
import java.util.List;
import java.util.Optional;

// A contract: no Spring annotation, method bodies, or instance state.
public interface ProductRepository {

    List<Product> findAll();

    Optional<Product> findById(Long id);

    Product save(Product product);

    void delete(Long id);
}
