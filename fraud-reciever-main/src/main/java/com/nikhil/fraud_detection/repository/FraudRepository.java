package com.nikhil.fraud_detection.repository;

import com.nikhil.fraud_detection.model.Fraud;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FraudRepository extends JpaRepository<Fraud, Long> {}
// placeholder
