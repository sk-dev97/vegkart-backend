
package com.vegkart.backend.Repository;

import com.vegkart.backend.Entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository
        extends JpaRepository<Products, Long> {
}
