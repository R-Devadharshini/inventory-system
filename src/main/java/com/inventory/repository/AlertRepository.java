// AlertRepository.java
package com.inventory.repository;
import com.inventory.model.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AlertRepository extends JpaRepository<Alert, Long> {}