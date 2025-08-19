package com.motorcycles.motorbike_service.controller;

import com.motorcycles.motorbike_service.entity.Motorbike;
import com.motorcycles.motorbike_service.service.MotorbikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/motorbikes")
public class MotorbikeController {

    private final MotorbikeService motorbikeService;

    @Autowired
    public MotorbikeController(MotorbikeService motorbikeService) {
        this.motorbikeService = motorbikeService;
    }

    // Obtener todas las motos
    @GetMapping
    public ResponseEntity<List<Motorbike>> getAllMotorbikes() {
        List<Motorbike> bikes = motorbikeService.getAllBikes();
        if (bikes.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204 No Content
        }
        return ResponseEntity.ok(bikes); // 200 OK
    }

    // Obtener una moto por su ID
    @GetMapping("/{id}")
    public ResponseEntity<Motorbike> getMotorbikeById(@PathVariable("id") Integer id) {
        Motorbike bike = motorbikeService.getMotorbikeId(id);
        if (bike == null) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
        return ResponseEntity.ok(bike); // 200 OK
    }

    // Guardar una nueva moto
    @PostMapping
    public ResponseEntity<Motorbike> saveMotorbike(@RequestBody Motorbike newBike) {
        Motorbike saved = motorbikeService.saveMotorbike(newBike);
        return ResponseEntity.ok(saved); // 200 OK
    }

    // Obtener todas las motos de un usuario específico
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Motorbike>> getMotorbikesByUserId(@PathVariable("userId") Integer userId) {
        List<Motorbike> bikes = motorbikeService.getByUserId(userId);
        if (bikes.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204 No Content
        }
        return ResponseEntity.ok(bikes); // 200 OK
    }
}

