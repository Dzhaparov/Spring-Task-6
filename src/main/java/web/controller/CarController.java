package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class CarController {
    @GetMapping(value = "/cars")
    public String getCar(@RequestParam(value = "count", defaultValue = "5") int count, Model model) {
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("Lexus", 2015, 154));
        cars.add(new Car("Lada", 2001, 2109));
        cars.add(new Car("Ford", 2020, 12));
        cars.add(new Car("BMW", 2010, 323));
        cars.add(new Car("GAZ", 1999, 4545));
        List<Car> resultList;
        if (count >= 5 || count < 0) {
            resultList = cars;
        } else {
            resultList = cars.stream().limit(count).collect(Collectors.toList());
        }
        model.addAttribute("cars", resultList);

        return "cars";
    }

}
