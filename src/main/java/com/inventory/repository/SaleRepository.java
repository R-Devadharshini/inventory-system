// SaleRepository.java
package com.inventory.repository;
import com.inventory.model.Product;
import com.inventory.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface SaleRepository extends JpaRepository<Sale, Long> {
    List<Sale> findByProductAndSaleDateAfter(Product product, LocalDate date);
}