package org.example.bai1.repository;

import jakarta.transaction.Transactional;
import org.example.bai1.entiry.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity + :qty WHERE p.sku = :sku")
    int stockIn(@Param("sku") String sku, @Param("qty") Integer qty);

    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity - :qty WHERE p.sku = :sku")
    int stockOut(@Param("sku") String sku, @Param("qty") Integer qty);

    @Modifying
    @Transactional
    @Query("DELETE FROM Product p WHERE p.id = :id")
    void deleteById(@Param("id") Long id);
}
