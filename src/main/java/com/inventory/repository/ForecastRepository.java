// ForecastRepository.java
package com.inventory.repository;
import com.inventory.model.Forecast;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ForecastRepository extends JpaRepository<Forecast, Long> {}