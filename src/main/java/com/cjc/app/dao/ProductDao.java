package com.cjc.app.dao;

import com.cjc.app.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductDao  extends JpaRepository<Product, Integer> {

    List<Product> findByProductName(String name);

    List<Product> findByCategoryAndPriceBetween(String category, Double minPrice, Double maxPrice);
}
