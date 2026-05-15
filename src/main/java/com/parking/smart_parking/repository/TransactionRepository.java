package com.parking.smart_parking.repository;

import com.parking.smart_parking.model.ParkingTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<ParkingTransaction, Long> {
    List<ParkingTransaction> findAllByOrderByIdDesc();
}