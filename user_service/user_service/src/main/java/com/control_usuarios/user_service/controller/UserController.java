package com.control_usuarios.user_service.controller;

import com.control_usuarios.user_service.entity.User;
import com.control_usuarios.user_service.models.Car;
import com.control_usuarios.user_service.models.Motorbike;
import com.control_usuarios.user_service.models.VehicleUser;
import com.control_usuarios.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Anotacion que es un controlador
@RestController
//Añades la ruta de la peticion http
@RequestMapping("/user")

public class UserController {

    //Propiedad o atributo de la clase servicio
    private final UserService userService;

    //Se autogenera el constructor de la clase Controller con su atributo
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    //Llamadas a peticiones get  hara esta funcion (dependiendo parametros pasados)
    @GetMapping
    //Devuelve la respuesta http al frontal segun la condicion y los USUARIOS CREADOS SI EXISTEN
    public ResponseEntity<List<User>> obtenerTodos() {
        List<User> users = userService.getAllUser();
        if (users.isEmpty()) {     //No contiene contenido o esta vacio
            return ResponseEntity.noContent().build(); //Devuelve nada o esta vacio y el numero http
        }
        return ResponseEntity.ok(users); //devuelve ok y los usuarios que existan
    }

    //Le pasamos esta direccion a la url con localhost y una variable id (Integer) para que de usuario segun su id
    @GetMapping("/{id}")       //Se añade la anotacion @PathVariable para que lo reconozca como variable el parametro
    public ResponseEntity<User> getUserId(@PathVariable("id") Integer id) {
        User user = userService.getUserById(id);
        if (user == null) {    // no encontrado o vacio
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    //Guardar un usuario
    @PostMapping
    //Se añade @RequestBody porque es una peticion que sube al servidor y tiene que mapear los datos a User
    ResponseEntity<User> guardarUsuario(@RequestBody User user) {
        User nuevoUsuario = userService.saveUser(user);
        return ResponseEntity.ok(nuevoUsuario);
    }
    @PostMapping("/car/{usuarioId}")
    public ResponseEntity<Car> guardarCarro(@PathVariable("usuarioId") Integer id, @RequestBody Car carro) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        Car nuevoCarro = userService.saveCarro(id, carro);
        return ResponseEntity.ok(nuevoCarro);
    }

    @PostMapping("/motorbike/{usuarioId}")
    public ResponseEntity<Motorbike> guardarMoto(@PathVariable("usuarioId") Integer id, @RequestBody Motorbike moto) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        Motorbike nuevaMoto = userService.saveMoto(id, moto);
        return ResponseEntity.ok(nuevaMoto);
    }

    @GetMapping("/cars/{usuarioId}")
    public ResponseEntity<List<Car>> listarCars(@PathVariable("usuarioId") Integer id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        List<Car> carros = userService.getCarByUser(id);
        return ResponseEntity.ok(carros);
    }

    @GetMapping("/motorbikes/{usuarioId}")
    public ResponseEntity<List<Motorbike>> listarMotorbikes(@PathVariable("usuarioId") Integer id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        List<Motorbike> motos = userService.getMotorbikes(id);
        return ResponseEntity.ok(motos);
    }

    @GetMapping("/vehiclesUser/{usuarioId}")
    public ResponseEntity <VehicleUser> listarVehiculos(@PathVariable("usuarioId") Integer id) {
        VehicleUser vehicleUser = userService.getUserWithVehicles(id);
        if (vehicleUser == null) {
            return ResponseEntity.notFound().build();
        }


        return ResponseEntity.ok(vehicleUser);
    }

}




