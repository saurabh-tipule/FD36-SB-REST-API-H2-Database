package com.cjc.app.rest;

import com.cjc.app.entity.Product;
import com.cjc.app.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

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

    //sorting
    // New: sort by price (direction query param: asc or desc). Defaults to asc.
    @GetMapping(value = "/getProducts/sortByPrice")
    public List<Product> getProductsSortedByPrice(@RequestParam(defaultValue = "asc") String direction) {
        return productService.getProductsSortedByPrice(direction);
    }

    //searching by name
    @GetMapping(value="/getProducts/searchByName/{name}")
    public List<Product> getProductsByName(@PathVariable ("name") String name) {
        return productService.getProductsByName(name);
    }

    //filtering data by category and price range (minPrice, maxPrice)
     @GetMapping(value="/getProducts/filter")
     public List<Product> getProductsByFilter(
             @RequestParam(required = false) String category,
             @RequestParam(required = false) Double minPrice,
             @RequestParam(required = false) Double maxPrice)
     {
         Map<String, String> filters = new HashMap<>();

         if (category != null && !category.isEmpty()) {
             filters.put("category", category);
         }
         if (minPrice !=null) {
             filters.put("minPrice", String.valueOf(minPrice));
         }
         if (maxPrice !=null) {
             filters.put("maxPrice", String.valueOf(maxPrice));
         }
         // Delegate to existing service method that accepts a Map
         return productService.getProductsByFilter(filters);
     }
}
