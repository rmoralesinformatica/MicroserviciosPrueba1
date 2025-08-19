package com.car_service.car_service.repository;

import com.car_service.car_service.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car,Integer> {

    List<Car>findByUserId(Integer userId);
}
