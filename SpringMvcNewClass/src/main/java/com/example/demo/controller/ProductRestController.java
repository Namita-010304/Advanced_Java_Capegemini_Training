package com.example.demo.controller;
import java.util.List;
import com.example.demo.model.Product;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductRestController {
    @Autowired
    private final ProductService productService;
    public ProductRestController(ProductService productService){
        this.productService=productService;
    }
    @GetMapping
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }
    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id){
        return productService.getProductById(id)
                .orElseThrow(()-> new RuntimeException("Product Not Found"));
    }
    @PostMapping
    public String addProduct(@RequestBody Product product){
        productService.saveProduct(product);
        return "Product saved successfully";
    }
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return "Product deleted";
    }
}
