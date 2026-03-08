package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private service.WeatherService weatherService;

    @GetMapping("/temperature")
    public String getTemperature(@RequestParam String city) {
        return weatherService.getCityWithTemperature(city);
    }
}
//POSTMAN REQUEST IS http://localhost:9091/weather/temperature?city=CITY-NAME