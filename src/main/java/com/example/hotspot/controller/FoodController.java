package com.example.hotspot.controller;

import com.example.hotspot.modal.FoodModal;
import com.example.hotspot.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.bind.annotation.*;

import java.lang.annotation.Documented;
@RestController
public class FoodController {
    @Autowired
    FoodService foodServ;


    @PostMapping("/SaveInfo")
    public FoodModal saveRestaurantInformation(FoodModal data){
        return foodServ.saveRestaurantInformation(data);
    }

}
