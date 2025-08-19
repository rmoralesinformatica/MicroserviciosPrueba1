package com.control_usuarios.user_service.service;

import com.control_usuarios.user_service.entity.User;
import com.control_usuarios.user_service.feignclients.CarFeignClient;
import com.control_usuarios.user_service.feignclients.MotorbikeFeignClient;
import com.control_usuarios.user_service.models.Car;
import com.control_usuarios.user_service.models.Motorbike;
import com.control_usuarios.user_service.models.VehicleUser;
import com.control_usuarios.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final CarFeignClient carFeignClient;
    private final MotorbikeFeignClient motorbikeFeignClient;

    @Autowired
    public UserService(UserRepository userRepository, CarFeignClient carFeignClient, MotorbikeFeignClient motorbikeFeignClient) {
        this.userRepository = userRepository;
        this.carFeignClient = carFeignClient;
        this.motorbikeFeignClient = motorbikeFeignClient;
    }

    public User saveUser(User newUser) {
        if (newUser.getName() == null || newUser.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni estar vacío");
        }
        if (newUser.getEmail() == null || newUser.getEmail().trim().isEmpty() || !newUser.getEmail().contains("@")) {
            throw new IllegalArgumentException("El email no es válido");
        }
        return userRepository.save(newUser);
    }

    // Obtener usuario por ID
    public User getUserById(Integer id) {
        return userRepository.findById(id).orElse(null);
    }

    // Obtener todos los usuarios
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    public Car saveCarro(int usuarioId, Car car) {
        car.setUsuarioId(usuarioId);
        return carFeignClient.save(car);
    }

    public List<Car> getCarByUser(Integer usuarioId) {
        List<Car> cars = carFeignClient.getCarsByUserId(usuarioId);
        return (cars != null) ? cars : Collections.emptyList(); // por si el servicio devuelve 204

    }


    public List<Motorbike> getMotorbikes(int usuarioId) {
        List<Motorbike> bikes = motorbikeFeignClient.getMotorbikesByUser(usuarioId);
        return (bikes != null) ? bikes : Collections.emptyList();
    }

    public Motorbike saveMoto(int usuarioId, Motorbike moto) {
        moto.setUsuarioId(usuarioId);
        return motorbikeFeignClient.saveMotorbike(moto);
    }



    public VehicleUser getUserWithVehicles(Integer usuarioId) {
        VehicleUser response = new VehicleUser();
        User user = getUserById(usuarioId);
        if (user == null) {
            return null;
        }

        List<Car> carList = getCarByUser(usuarioId);
        List<Motorbike> motoList = getMotorbikes(usuarioId);  // Ahora sí trae motos reales

        response.setUsuario(user);
        response.setCoches(carList);
        response.setMotos(motoList);

        return response;
    }

}


