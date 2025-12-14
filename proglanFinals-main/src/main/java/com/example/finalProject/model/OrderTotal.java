package com.example.finalProject.model;

public class OrderTotal {
    private Double regularBillTotal;
    private Double discountedBillTotal;

    public OrderTotal(Double regularBillTotal, Double discountedBillTotal){
        this.regularBillTotal = regularBillTotal;
        this.discountedBillTotal = discountedBillTotal;
    }

    public Double getRegularBillTotal() { return regularBillTotal; }
    public Double getDiscountedBillTotal() { return discountedBillTotal; }
    public void setRegularBillTotal(Double regularBillTotal) { this.regularBillTotal = regularBillTotal; }
    public void setDiscountedBillTotal(Double discountedBillTotal) { this.discountedBillTotal = discountedBillTotal; }
}
