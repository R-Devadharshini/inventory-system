package com.inventory.controller;

import com.inventory.model.Forecast;
import com.inventory.repository.ForecastRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/forecast")
@CrossOrigin("*")
public class ForecastController {

    private final ForecastRepository forecastRepository;

    public ForecastController(ForecastRepository forecastRepository) {
        this.forecastRepository = forecastRepository;
    }

    // EXACTLY AS IN YOUR PDF → GET /forecast/{productId}
    @GetMapping("/{productId}")
    public List<Forecast> getForecastByProduct(@PathVariable Long productId) {
        return forecastRepository.findAll().stream()
                .filter(f -> f.getProduct() != null)
                .filter(f -> productId.equals(f.getProduct().getId()))
                .toList();
    }

    // Bonus: See all forecasts
    @GetMapping
    public List<Forecast> getAllForecasts() {
        return forecastRepository.findAll();
    }
}