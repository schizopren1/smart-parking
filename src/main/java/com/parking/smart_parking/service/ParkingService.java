package com.parking.smart_parking.service;

import com.parking.smart_parking.model.ParkingSpot;
import com.parking.smart_parking.model.User;
import com.parking.smart_parking.model.ParkingTransaction;
import com.parking.smart_parking.repository.ParkingSpotRepository;
import com.parking.smart_parking.repository.UserRepository;
import com.parking.smart_parking.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingService {

    @Autowired
    private ParkingSpotRepository parkingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // 1. Отримати всі місця (і вільні, і зайняті)
    public List<ParkingSpot> getAllSpots() {
        return parkingRepository.findAll();
    }

    // 2. Отримати баланс користувача
    public Double getUserBalance(Long userId) {
        return userRepository.findById(userId)
                .map(User::getBalance)
                .orElse(0.0);
    }

    // 3. Поповнити баланс
    public String addBalance(Long userId, Double amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Користувача не знайдено"));
        user.setBalance(user.getBalance() + amount);
        userRepository.save(user);
        return "Баланс успішно поповнено на " + amount + "₴";
    }

    // 4. Орендувати місце + Зберегти в історію
    public String rentSpot(Long userId, Long spotId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Користувача не знайдено"));
        ParkingSpot spot = parkingRepository.findById(spotId)
                .orElseThrow(() -> new RuntimeException("Місце не знайдено"));

        if (spot.isOccupied()) return "Помилка: Місце вже зайняте!";
        if (user.getBalance() < spot.getPricePerHour()) return "Помилка: Недостатньо коштів!";

        // Логіка оплати
        user.setBalance(user.getBalance() - spot.getPricePerHour());
        spot.setOccupied(true);

        userRepository.save(user);
        parkingRepository.save(spot);

        // СТВОРЕННЯ ЗАПИСУ В ІСТОРІЇ
        ParkingTransaction transaction = new ParkingTransaction(
                user.getName(),
                spot.getSpotNumber(),
                spot.getPricePerHour()
        );
        transactionRepository.save(transaction);

        return "Оренда успішна! Знято " + spot.getPricePerHour() + "₴";
    }

    // 5. Виїзд з парковки
    public String releaseSpot(Long spotId) {
        ParkingSpot spot = parkingRepository.findById(spotId)
                .orElseThrow(() -> new RuntimeException("Місце не знайдено"));
        spot.setOccupied(false);
        parkingRepository.save(spot);
        return "Виїзд підтверджено. Місце " + spot.getSpotNumber() + " тепер вільне.";
    }

    // 6. Отримати історію транзакцій (останні зверху)
    public List<ParkingTransaction> getHistory() {
        return transactionRepository.findAllByOrderByIdDesc();
    }
}