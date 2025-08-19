package com.control_usuarios.user_service.feignclients;

import com.control_usuarios.user_service.models.Car;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Se añade el nombre del microservicio que vas a traer y su puerto
@FeignClient(name = "car-service",url = "${car.service.url}",path = "/cars")

public interface CarFeignClient {

    @PostMapping()
    Car save(@RequestBody Car car);

    @GetMapping
    List<Car> getAllCars();

    @GetMapping("/{id}")
    Car getCarById(@PathVariable("id") Integer id);

    @GetMapping("/user/{userId}")
    List<Car> getCarsByUserId(@PathVariable("userId") Integer userId);
}
