package com.dresskart.controller;
import com.dresskart.repo.ProductRepository; import com.dresskart.model.Product;
import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/products")
public class ProductController {
 private final ProductRepository products; public ProductController(ProductRepository p){products=p;}
 @GetMapping public List<Product> all(){return products.findAll();}
}