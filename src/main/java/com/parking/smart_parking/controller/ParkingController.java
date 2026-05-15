package com.parking.smart_parking.controller;

import com.parking.smart_parking.model.ParkingSpot;
import com.parking.smart_parking.model.ParkingTransaction;
import com.parking.smart_parking.service.ParkingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
@Tag(name = "Smart Parking API", description = "Управління парковкою, балансом та історією")
public class ParkingController {

    @Autowired
    private ParkingService parkingService;

    @GetMapping("/all")
    @Operation(summary = "Отримати статус усіх паркувальних місць")
    public List<ParkingSpot> getAllSpots() {
        return parkingService.getAllSpots();
    }

    @GetMapping("/user/{id}/balance")
    @Operation(summary = "Отримати актуальний баланс користувача")
    public Double getBalance(@PathVariable Long id) {
        return parkingService.getUserBalance(id);
    }

    @PostMapping("/user/{id}/add-balance")
    @Operation(summary = "Поповнити гаманець користувача")
    public String addBalance(@PathVariable Long id, @RequestParam Double amount) {
        return parkingService.addBalance(id, amount);
    }

    @PostMapping("/rent")
    @Operation(summary = "Орендувати місце (знімає кошти та створює транзакцію)")
    public String rent(@RequestParam Long userId, @RequestParam Long spotId) {
        return parkingService.rentSpot(userId, spotId);
    }

    @PostMapping("/exit/{id}")
    @Operation(summary = "Звільнити місце при виїзді")
    public String exit(@PathVariable Long id) {
        return parkingService.releaseSpot(id);
    }

    @GetMapping("/history")
    @Operation(summary = "Отримати історію останніх оренд")
    public List<ParkingTransaction> getHistory() {
        return parkingService.getHistory();
    }
}