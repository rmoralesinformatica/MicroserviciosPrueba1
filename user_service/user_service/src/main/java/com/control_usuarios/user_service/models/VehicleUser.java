package com.control_usuarios.user_service.models;

import com.control_usuarios.user_service.entity.User;

import java.util.List;

public class VehicleUser {
    private Integer id;
    private User usuario;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    private List<Car> coches ;
    private List<Motorbike> motos;

    public List<Car> getCar() {
        return coches;
    }
    public List<Motorbike> getMoto() {
        return motos;
    }

    // GETTERS AND SETTERS

    public void setUsuario(User usuario) {
        this.usuario = usuario;
    }

    public List<Car> getCoches() {
        return coches;
    }

    public List<Motorbike> getMotos() {
        return motos;
    }

    public User getUsuario() {
        return usuario;
    }

    public void setCoches(List<Car> coches) {
        this.coches = coches;
    }

    public void setMotos(List<Motorbike> motos) {
        this.motos = motos;
    }

    public VehicleUser() {
    }
}

