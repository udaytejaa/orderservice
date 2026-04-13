package com.example.order_service.dto;

public class OrderDTO {

    private int id;
    private  String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public OrderDTO(int id,String name) {
        this.id = id;
        this.name =name;
    }

    public void setId(int id) {
        this.id = id;
    }


    }

