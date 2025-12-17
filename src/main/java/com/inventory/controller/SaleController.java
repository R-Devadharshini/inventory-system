package com.inventory.controller;

import com.inventory.model.Sale;
import com.inventory.repository.SaleRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/sales")
@CrossOrigin("*")
public class SaleController {
    private final SaleRepository repo;
    public SaleController(SaleRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Sale> getAll() { return repo.findAll(); }

    @PostMapping
    public Sale recordSale(@RequestBody Sale sale) {
        return repo.save(sale);
    }
}