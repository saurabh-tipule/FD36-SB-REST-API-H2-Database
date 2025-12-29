package com.cjc.app.service;

import com.cjc.app.entity.Product;

import java.util.List;
import java.util.Map;

public interface ProductService {

    List<Product> getAllProducts();

    Product getProductById(int id);

    Product saveProduct(Product product);

    String deleteProduct(int id);

    Product editProduct(int id, Product product);

    List<Product> getProductsByPagination(int pageNumber, int pageSize);

    List<Product> getProductsSortedByPrice(String direction);

    List<Product> getProductsByName(String name);

    List<Product> getProductsByFilter(Map<String, String> filters);
}
