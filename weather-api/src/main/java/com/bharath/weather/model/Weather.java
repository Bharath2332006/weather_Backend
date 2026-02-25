package com.bharath.weather.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "weather")
@Data
public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private Double temperature;

    private Double humidity;

    private Double pressure;

    private Double heatIndex;

    private String weatherCondition;
}	