package com.car_service.car_service.service;


import com.car_service.car_service.entity.Car;
import com.car_service.car_service.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {
    private final CarRepository carRepository;

    @Autowired
    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }
    // Metodo para guardar un coche
    public Car saveCar(Car newCar){
        if(newCar.getBrand()==null || newCar.getBrand().trim().isEmpty()){
            throw new IllegalArgumentException("Invalid brand");
        }
        if (newCar.getDesign() == null || newCar.getDesign().trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid desing ");
        }
        return carRepository.save(newCar);
    }

    //Metodo para obtener una lista de los coches guardados
    public List<Car> AllCars() {
        return carRepository.findAll();
    }

    //Devuelve un coche si le añades su id
    public Car getCarId(Integer id) {
        return carRepository.findById(id).orElse(null);
    }

    //Ver los coches que tiene un usuario
    public List<Car>getByUserId(Integer usuarioId){
        return carRepository.findByUserId(usuarioId);
    }

}
