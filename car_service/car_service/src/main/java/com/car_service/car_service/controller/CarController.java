package com.car_service.car_service.controller;

import com.car_service.car_service.entity.Car;
import com.car_service.car_service.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarController {
    private final CarService carService;

@Autowired
    public CarController(CarService carService) {
        this.carService = carService;
    }

    //Llamadas a peticiones get hara esta funcion (dependiendo parametros pasados)
    @GetMapping
    //Devuelve la respuesta http al frontal segun la condicion y los COCHES CREADOS SI EXISTEN
    public ResponseEntity<List<Car>> getCarsId() {
        List<Car> cars = carService.AllCars();
        if (cars.isEmpty()) {     //No contiene contenido o esta vacio
            return ResponseEntity.noContent().build(); //Devuelve nada o esta vacio y el numero http
        }
        return ResponseEntity.ok(cars); //devuelve ok y los usuarios que existan
    }

    //Le pasamos esta direccion a la url con localhost y una variable id (Integer) para que de usuario segun su id
    @GetMapping("/{id}")       //Se añade la anotacion @PathVariable para que lo reconozca como variable el parametro
    public ResponseEntity<Car> getCarId(@PathVariable("id") Integer id) {
        Car car = carService.getCarId(id);
        if (car == null) {    // no encontrado o vacio
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(car);
    }

    //Guardar un COCHE
    @PostMapping
    //Se añade @RequestBody porque es una peticion que sube al servidor y tiene que mapear los datos a User
    ResponseEntity<Car> saveC(@RequestBody Car new_car) {
        Car newCar = carService.saveCar(new_car);
        return ResponseEntity.ok(newCar);
    }

    // VER LOS COCHES DE UN USUARIO
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Car>>listCarUserId(@PathVariable("userId") Integer id){
    List<Car> newCar = carService.getByUserId(id);
        if (newCar.isEmpty()) {     //No contiene contenido o esta vacio
            return ResponseEntity.noContent().build(); //Devuelve nada o esta vacio y el numero http
        }
        return ResponseEntity.ok(newCar);
    }
}
