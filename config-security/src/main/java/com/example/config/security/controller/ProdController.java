package com.example.config.security.controller;

import com.example.config.security.entity.Product;
import com.example.config.security.repo.ProdRepo;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProdController {

    private ProdRepo productRepo;

    public ProdController(ProdRepo productRepo) {
        this.productRepo = productRepo;
    }

    @GetMapping
    public ResponseEntity<List<Product>> findAll() {
        List<Product> prod = productRepo.findAll();

        if (prod != null && !prod.isEmpty()) {
            return ResponseEntity.ok(prod);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Product> PostProduct(@RequestBody @Valid Product e){
        return ResponseEntity.status(HttpStatus.CREATED).body(productRepo.save(e));
    }
}
