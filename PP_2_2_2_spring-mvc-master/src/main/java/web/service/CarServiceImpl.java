package web.service;

import org.springframework.stereotype.Service;
import web.controller.Car;

import java.util.Arrays;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final List<Car> allCars = Arrays.asList(
            new Car("BMW", "Black", 2020),
            new Car("Mazda", "White", 2016),
            new Car("Toyota", "Red", 2025),
            new Car("Tesla", "Blue", 2020),
            new Car("Audi", "Green", 2024)
    );

    @Override
    public List<Car> getCars(int count) {
        int limit = Math.min(count, allCars.size());
        return allCars.stream()
                .limit(limit)
                .toList();
    }
}
