package web.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.service.CarService;



import java.util.List;

@Controller
public class CarController {

    private final CarService carService;
    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    @RequestMapping("/cars")
    public String getCars(@RequestParam(defaultValue = "5") int count,
            Model model) {

        List<Car> countedCars = carService.getCars(count);

        model.addAttribute("result", "Cars (count: " + countedCars.size() + ")");
        model.addAttribute("cars", countedCars);
        return "cars";
    }
}

