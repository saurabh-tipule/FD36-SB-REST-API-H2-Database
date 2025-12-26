package com.cjc.app.service;

import com.cjc.app.entity.Product;

import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    Product getProductById(int id);

    Product saveProduct(Product product);

    String deleteProduct(int id);

    Product editProduct(int id, Product product);

    List<Product> getProductsByPagination(int pageNumber, int pageSize);
}
