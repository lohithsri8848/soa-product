package com.example.SOA_Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @Autowired
    ProductRepository pr;

    @PostMapping("/insert")
    public Product insert(@RequestBody Product p) {
        return pr.save(p);
    }

    @GetMapping("/retrieve/{pid}")
    public Product retrieve(@org.springframework.web.bind.annotation.PathVariable int pid) {
        return pr.findById(pid).orElse(null);
    }
}