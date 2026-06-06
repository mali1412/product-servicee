package com.product.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.product.api.dto.out.DtoProductOut;
import com.product.api.entity.Product;

@Repository
public interface RepoProduct extends JpaRepository<Product, Integer> {
    @Query(value = "SELECT p.*, c.category, pi.image " +
                   "FROM product p " +
                   "INNER JOIN category c ON c.category_id = p.category_id " +
                   "INNER JOIN product_image pi ON pi.product_id = p.product_id " +
                   "WHERE p.product_id = :product_id", nativeQuery = true)
    DtoProductOut getProduct(Integer product_id);

    @Query(value = "SELECT p.*, c.category, pi.image " +
               "FROM product p " +
               "INNER JOIN category c ON c.category_id = p.category_id " +
               "INNER JOIN product_image pi ON pi.product_id = p.product_id " +
               "WHERE p.gtin = :gtin", nativeQuery = true)
    DtoProductOut getProductByGtin(String gtin);

    @Modifying
    @Transactional
    @Query(value = "UPDATE product SET stock = stock - :quantity WHERE gtin = :gtin", nativeQuery = true)
    void updateStock(@Param("gtin") String gtin, @Param("quantity") Integer quantity);
}
