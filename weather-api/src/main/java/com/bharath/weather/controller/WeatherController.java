package com.bharath.weather.controller;
import org.springframework.web.multipart.MultipartFile;
import com.bharath.weather.model.Weather;
import com.bharath.weather.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) throws Exception {
        return weatherService.uploadCsv(file);
    }
    @GetMapping
    public List<Weather> getAll() {
        return weatherService.getAllWeather();
    }
}