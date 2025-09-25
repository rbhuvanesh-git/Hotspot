package com.example.hotspot.repository;

import com.example.hotspot.modal.FoodModal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodRepository extends JpaRepository<FoodModal, Long> {

}
