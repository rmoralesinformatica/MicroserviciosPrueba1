package com.motorcycles.motorbike_service.repository;

import com.motorcycles.motorbike_service.entity.Motorbike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MotorbikeRepository extends JpaRepository<Motorbike, Integer> {
    // Buscar todas las motos que pertenecen a un usuario por su ID
    List<Motorbike> findByUserId(Integer userId);
}
