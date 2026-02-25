package com.bharath.weather.service;

import com.bharath.weather.model.Weather;
import com.bharath.weather.repository.WeatherRepository;
import com.bharath.weather_api.util.CsvParser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final WeatherRepository weatherRepository;
    private final CsvParser csvParser;

    public String uploadCsv(MultipartFile file) throws Exception {

        List<Weather> data = csvParser.parse(file);

        weatherRepository.saveAll(data);

        return "Inserted rows: " + data.size();
    }

    public List<Weather> getAllWeather() {
        return weatherRepository.findAll();
    }
}