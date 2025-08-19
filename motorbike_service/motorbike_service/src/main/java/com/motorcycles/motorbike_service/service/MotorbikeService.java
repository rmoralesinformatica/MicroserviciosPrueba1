package com.motorcycles.motorbike_service.service;

import com.motorcycles.motorbike_service.entity.Motorbike;
import com.motorcycles.motorbike_service.repository.MotorbikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MotorbikeService {
    private final MotorbikeRepository motorbikeRepository;

    @Autowired
    public MotorbikeService(MotorbikeRepository motorbikeRepository) {
        this.motorbikeRepository = motorbikeRepository;
    }
    // Metodo para guardar una moto
    public Motorbike saveMotorbike(Motorbike newMotorbike){
        if(newMotorbike.getBrand()==null || newMotorbike.getBrand().trim().isEmpty()){
            throw new IllegalArgumentException("Invalid brand");
        }
        if (newMotorbike.getDesign() == null || newMotorbike.getDesign().trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid desing ");
        }
        return motorbikeRepository.save(newMotorbike);
    }

    //Metodo para obtener una lista de los coches guardados
    public List<Motorbike> getAllBikes() {
        return motorbikeRepository.findAll();
    }

    //Devuelve un coche si le añades su id
    public Motorbike getMotorbikeId(Integer id) {
        return motorbikeRepository.findById(id).orElse(null);
    }

    //Ver los coches que tiene un usuario
    public List<Motorbike>getByUserId(Integer usuarioId){
        return motorbikeRepository.findByUserId(usuarioId);
    }

}

