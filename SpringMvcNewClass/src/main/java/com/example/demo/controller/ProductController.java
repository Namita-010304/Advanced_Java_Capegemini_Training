package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;
import jakarta.servlet.ServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/products")      // can use at class level and method level
@SessionAttributes("product")       // so that session data remains same
public class ProductController {

    private ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @ModelAttribute("product")
    public Product getProduct(){
        return new Product();
    }
    @GetMapping("/home")
    public String home(){
        return "home";
    }
    @GetMapping("/list")
    public String viewProducts(Model model){
        model.addAttribute("products",productService.getAllProducts());
        return "product-list";
    }
    @GetMapping("/add")
    public  String showAddForm(){
        return "product-form";
    }

    @PostMapping("/save")
    public  String saveProduct( @Valid @ModelAttribute("product")Product product,
                                BindingResult result,
                                SessionStatus status){
        if(result.hasErrors()) {
            return "product-form";
        }
        productService.saveProduct(product);
        status.setComplete();
        return "redirect:/products/list";
    }
    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model, ServletRequest servletRequest){
        Product product = productService.getProductById(id)
                            .orElseThrow(() -> new RuntimeException("Product Not found!"));
        model.addAttribute("product",product);
        return "product-form";
    }
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id, ServletRequest servletRequest){ // only 1 att is these in this func
        if(productService.getProductById(id).isEmpty()){ // optional !comapred with null
            throw  new RuntimeException("Cannot Delete.Product not found");
        }
        productService.deleteProduct(id);
        return "redirect:/products/list";
    }
    @GetMapping("/count")
    @ResponseBody
    public String getProductCount(){
        return "Total Products = " + productService.getAllProducts().size();
    }
    @ExceptionHandler(RuntimeException.class)
    public String handleRuntimeExcpetion(RuntimeException ex , Model model){
        model.addAttribute("errorMessage",ex.getMessage());
        return "error-page";
    }
}

