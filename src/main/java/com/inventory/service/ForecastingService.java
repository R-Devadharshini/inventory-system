package com.inventory.service;

import com.inventory.model.*;
import com.inventory.repository.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class ForecastingService {

    private final ProductRepository productRepo;
    private final SaleRepository saleRepo;
    private final ForecastRepository forecastRepo;
    private final AlertRepository alertRepo;

    public ForecastingService(ProductRepository productRepo, SaleRepository saleRepo,
                              ForecastRepository forecastRepo, AlertRepository alertRepo) {
        this.productRepo = productRepo;
        this.saleRepo = saleRepo;
        this.forecastRepo = forecastRepo;
        this.alertRepo = alertRepo;
    }

    @Scheduled(cron = "0 0 2 * * *") // Every day at 2 AM
    @Transactional
    public void generateForecastAndAlerts() {
        List<Product> products = productRepo.findAll();

        for (Product p : products) {
            LocalDate from = LocalDate.now().minusDays(30);
            List<Sale> sales = saleRepo.findByProductAndSaleDateAfter(p, from);

            double totalSold = sales.stream().mapToInt(Sale::getQuantity).sum();
            double avgDailySales = sales.isEmpty() ? 0 : totalSold / 30.0;
            double predictedNeed = avgDailySales * 30;

            // Save Forecast
            Forecast f = new Forecast();
            f.setProduct(p);
            f.setPredictedStockNeeded(predictedNeed);
            f.setMonth(LocalDate.now().plusMonths(1));
            forecastRepo.save(f);

            // Auto Restock Alert
            if (p.getStock() < predictedNeed) {
                Alert alert = new Alert();
                alert.setProduct(p);
                alert.setMessage("RESTOCK NOW! " + p.getName() + 
                    " | Only " + p.getStock() + " left, need " + 
                    String.format("%.0f", predictedNeed) + " for next 30 days");
                alertRepo.save(alert);
            }
        }
    }
}