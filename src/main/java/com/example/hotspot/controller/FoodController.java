package com.example.hotspot.controller;

import com.example.hotspot.modal.FoodModal;
import com.example.hotspot.service.FoodService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
//import org.springframework.web.bind.annotation.*;

import java.lang.annotation.Documented;
@RestController
public class FoodController {
    @Autowired
    FoodService foodServ;
    Logger log = LoggerFactory.getLogger(FoodController.class);


    @PostMapping("/SaveInfo")
    public FoodModal saveRestaurantInformation(FoodModal data){
        return foodServ.saveRestaurantInformation(data);
    }

    @GetMapping("/intro/{x}")
    public String welcome(@PathVariable String x){
     log.info("Have started");
        return "Welcome, "+x;
    }

}
