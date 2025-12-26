package com.cjc.app.rest;

import com.cjc.app.entity.Product;
import com.cjc.app.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

    private ProductService productService;

    @Autowired
    public void setProductService(ProductService productService) {
        this.productService = productService;
    }

    // Define your endpoints here
    //getAllproducts
    @GetMapping(value="/getAllproducts")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    //getProductById
    @GetMapping(value="/getProductById/{id}")
    public Product getProductById(@PathVariable ("id") int id) {
        return productService.getProductById(id);
    }

    //addProduct
    @PostMapping(value="/addProduct")
    public Product addProduct(@RequestBody Product product){
        return productService.saveProduct(product);
    }

    //updateProduct
    @PutMapping(value="/updateProduct")
    public Product updateProduct(@RequestBody Product product){
        return productService.saveProduct(product);
    }

    //deleteProduct
    @DeleteMapping(value="/deleteProduct/{id}")
    public String deleteProduct(@PathVariable ("id") int id) {
       String msg =productService.deleteProduct(id);
       return  msg;
    }

    //PatchMapping to Edit Product Details
    @PatchMapping(value="/editProduct/{id}")
    public Product editProduct(@PathVariable ("id") int id, @RequestBody Product product) {
        return productService.editProduct(id, product);
    }

    //pagination
    @GetMapping(value="/getProducts/page")
    public List<Product> getProductsByPagination(@RequestParam (defaultValue = "0") int  pageNumber,
                                                 @RequestParam (defaultValue = "5") int pageSize) {
        return productService.getProductsByPagination(pageNumber, pageSize);
    }

}
