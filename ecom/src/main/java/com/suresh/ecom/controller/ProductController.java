package com.suresh.ecom.controller;

import com.suresh.ecom.model.Product;
import com.suresh.ecom.service.ProductService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String hello(){
        return "Hello";
    }

    @GetMapping("/products")
    public List<Product> getProducts(){
        return service.getProducts();
    }

    @GetMapping("/product/{id}")
    public Product getProductById(@PathVariable int id){
        return service.getProductById(id);
    }

    @PostMapping("/product")
    public void addProduct(@RequestPart Product product,
                           @RequestPart MultipartFile imageFile) throws IOException {
        service.addProduct(product, imageFile);
    }

    @GetMapping("/product/{productId}/image")
    public byte[] getImageByProductId(@PathVariable int productId){
        Product product = service.getProductById(productId);
        byte[] imageFile = product.getImageData();

        return imageFile;
    }

    @PutMapping("/product/{id}")
    public String updateProduct(@PathVariable int id,
                                @RequestPart Product product,
                                @RequestPart MultipartFile imageFile ) throws IOException {
        service.updateProduct(id, product, imageFile);
        return "Product updated successfully";
    }

    @DeleteMapping("/product/{id}")
    public String deleteProduct(@PathVariable int id){
        service.deleteProduct(id);
        return "Product deleted successfully";
    }
}
