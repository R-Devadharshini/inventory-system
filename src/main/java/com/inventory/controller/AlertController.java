package com.inventory.controller;

import com.inventory.model.Alert;
import com.inventory.repository.AlertRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/alerts")
@CrossOrigin("*")
public class AlertController {
    private final AlertRepository repo;
    public AlertController(AlertRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Alert> getAll() { return repo.findAll(); }

    @PostMapping("/send")
    public String triggerAlert() {
        // This can be used to manually trigger
        return "Alert system active!";
    }
}