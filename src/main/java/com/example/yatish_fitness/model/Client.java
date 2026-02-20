package com.example.yatish_fitness.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "clients")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Client {

    @Id
    private String id;

    // Contact
    private String name;
    private String mobile;
    private String email;
    private String city;

    // Body
    private Integer age;
    private Double height;
    private Double weight;
    private Double bmi;
    private String goal;

    // Lifestyle
    private String medical;
    private String diet;
    private String smoking;
    private String alcohol;

    // Payment
    private Boolean paymentStatus;
}
