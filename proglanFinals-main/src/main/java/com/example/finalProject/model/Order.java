package com.example.finalProject.model;

public class Order {
    private Long id;
    private String orderName;
    private Double price;
    private Boolean isDiscounted = false;

    public Order() {}

    public Order(Long id, String orderName, Double price, Boolean isDiscounted){
        this.id = id;
        this.orderName = orderName;
        this.price = price;
        this.isDiscounted = (isDiscounted != null) ? isDiscounted : false;
    }

    public void setId(Long id){
        this.id = id;
    }

    public void setOrderName(String orderName){
        this.orderName = orderName;
    }

    public void setPrice(Double price){
        this.price = price;
    }

    public void setDiscounted(Boolean discounted){
        this.isDiscounted = (discounted != null) ? discounted : false;
    }

    public Long getId(){
        return id;
    }

    public String getOrderName(){
        return orderName;
    }

    public Double getPrice(){
        return price;
    }

    public Boolean getDiscounted(){
        return isDiscounted;
    }
}
