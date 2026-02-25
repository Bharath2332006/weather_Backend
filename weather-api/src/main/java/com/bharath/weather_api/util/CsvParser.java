package com.bharath.weather_api.util;

import com.bharath.weather.model.Weather;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class CsvParser {

    public List<Weather> parse(MultipartFile file) throws Exception {

        List<Weather> list = new ArrayList<>();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");

        try (BufferedReader reader =
                     new BufferedReader(new InputStreamReader(file.getInputStream()))) {

            String line;
            boolean first = true;

            while ((line = reader.readLine()) != null) {

                if (first) {
                    first = false;
                    continue;
                }

                String[] data = line.split(",");

                LocalDateTime dateTime =
                        LocalDateTime.parse(data[0].trim(), formatter);

                Weather w = new Weather();

                w.setDate(dateTime.toLocalDate());
                w.setWeatherCondition(data[1]);
                w.setHeatIndex(parseDoubleSafe(data[5]));
                w.setHumidity(parseDoubleSafe(data[6]));
                w.setPressure(parseDoubleSafe(data[8]));
                w.setTemperature(parseDoubleSafe(data[11]));

                list.add(w);
            }
        }

        return list;
    }

    private Double parseDoubleSafe(String value) {
        try {
            if (value == null || value.trim().isEmpty()
                    || value.equals("-9999")) {
                return null;
            }
            return Double.parseDouble(value.trim());
        } catch (Exception e) {
            return null;
        }
    }
}