package com.example.hotspot.modal;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "Food_Restaurant_information")
public class FoodModal {
    @Id
    @GeneratedValue
    private Long id;
    private String restaurantName;
    private String restaurantAddress;
    private String dishName;
    private Float dishPrice;
    private Date dateEstablished;
    private String updatedBy;
    private Date updatedAt;


}
