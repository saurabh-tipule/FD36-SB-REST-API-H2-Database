package com.cjc.app.service;

import com.cjc.app.dao.ProductDao;
import com.cjc.app.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private ProductDao productDao;

    public ProductServiceImpl(ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public List<Product> getAllProducts() {
        return productDao.findAll();
    }

    @Override
    public Product getProductById(int id) {
        return productDao.findById(id).get();
    }

    @Override
    public Product saveProduct(Product product) {
        return productDao.save(product);
    }

    @Override
    public String deleteProduct(int id) {

        if(productDao.existsById(id)) {
            productDao.deleteById(id);
            return "Product deleted successfully.";
        }
        return "Product not found.";
    }

    @Override
    public Product editProduct(int id, Product product) {

        if(productDao.existsById(id)) {
            Product existingProduct = productDao.findById(id).get();

            if(product.getProductName() != null) {
                existingProduct.setProductName(product.getProductName());
            }
            if(product.getPrice() != 0) {
                existingProduct.setPrice(product.getPrice());
            }
            if(product.getCategory() != null) {
                existingProduct.setCategory(product.getCategory());
            }
            if(product.getStockQuantity()!= 0) {
                existingProduct.setStockQuantity(product.getStockQuantity());
            }

            return productDao.save(existingProduct);
        }
        return null;
    }

    @Override
    public List<Product> getProductsByPagination(int pageNumber, int pageSize) {

        Pageable page= PageRequest.of(pageNumber,pageSize);

         Page data =  productDao.findAll(page);

            if(data.hasContent()){
              List<Product> productList =(List<Product>) data.getContent();
              return  productList;
            }
        return Collections.emptyList();
    }


}
