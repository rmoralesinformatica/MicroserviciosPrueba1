package com.control_usuarios.user_service.models;

public class Motorbike {
    private Integer id;
    private String brand;
    private String design;
    private int usuarioId;

    public int getUsuarioId() {
        return usuarioId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getDesign() {
        return design;
    }

    public void setDesign(String design) {
        this.design = design;
    }

    public Motorbike() {
    }
}
