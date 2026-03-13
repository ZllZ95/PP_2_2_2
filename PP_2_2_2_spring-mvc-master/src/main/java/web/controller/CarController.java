package web.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


import java.util.Arrays;
import java.util.List;

@Controller
public class CarController {

    List<Car> allCars = Arrays.asList(
            new Car("BMW", "Black", 2020),
            new Car("Mazda", "White", 2016),
            new Car("Toyota", "Red", 2025),
            new Car("Tesla", "Blue", 2020),
            new Car("Audi", "Green", 2024));

    @GetMapping
    @RequestMapping("/cars")
    public String getCars(@RequestParam(defaultValue = "5") int count,
            Model model) {
        int limit = Math.min(count, allCars.size());
        List<Car> countedCars = allCars.stream()
                .limit(limit)
                .toList();
        model.addAttribute("result", "Cars (count: " + limit + ")");
        model.addAttribute("cars", countedCars);
        return "cars";
    }
}

