package com.bharath.weather_api.util;

import com.bharath.weather.model.Weather;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvParserTest {

    @Test
    void testParse() throws Exception {
        CsvParser parser = new CsvParser();
        String content = "Date,Condition,A,B,C,HeatIndex,Humidity,D,Pressure,E,F,Temperature\n20230101-12:00,Sunny,0,0,0,30.5,60.0,0,1013.2,0,0,25.0";
        MockMultipartFile file = new MockMultipartFile("file", "test.csv", "text/csv", content.getBytes());

        List<Weather> result = parser.parse(file);

        assertEquals(1, result.size());
        Weather w = result.get(0);
        assertEquals(LocalDate.of(2023, 1, 1), w.getDate());
        assertEquals("Sunny", w.getWeatherCondition());
        assertEquals(30.5, w.getHeatIndex());
        assertEquals(60.0, w.getHumidity());
        assertEquals(1013.2, w.getPressure());
        assertEquals(25.0, w.getTemperature());
    }
}
