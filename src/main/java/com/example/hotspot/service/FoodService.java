package com.example.hotspot.service;

import com.example.hotspot.modal.FoodModal;
import com.example.hotspot.repository.FoodRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FoodService {
    @Autowired
    FoodRepository foodRepo;
    Logger logger = LoggerFactory.getLogger(FoodService.class);



    public FoodModal saveRestaurantInformation (FoodModal data){
       logger.info("Data saved successfully");
        return foodRepo.save(data);
    }


}
