// user_service/.../clients/MotorbikeClient.java
package com.control_usuarios.user_service.feignclients;

import com.control_usuarios.user_service.models.Motorbike;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        name = "motorbike-service", url  = "${motorbike.service.url}",
        path = "/motorbikes" // <-- coincide con @RequestMapping("/motorbikes")
)
public interface MotorbikeFeignClient {

    @GetMapping
    List<Motorbike> getAllMotorbikes();

    @GetMapping("/{id}")
    Motorbike getMotorbikeById(@PathVariable("id") Integer id);

    @GetMapping("/user/{userId}")
    List<Motorbike> getMotorbikesByUser(@PathVariable("userId") Integer userId);

    @PostMapping
    Motorbike saveMotorbike(@RequestBody Motorbike newBike);
}
