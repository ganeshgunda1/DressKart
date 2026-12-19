package com.dresskart.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="shop_orders")
public class ShopOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String customerEmail; private double total; private String paymentMethod; private String status="PLACED"; private LocalDateTime createdAt=LocalDateTime.now();
 @Column(length=4000) private String items;
 public ShopOrder(){} public ShopOrder(String e,double t,String p,String i){customerEmail=e;total=t;paymentMethod=p;items=i;}
 public Long getId(){return id;} public String getCustomerEmail(){return customerEmail;} public double getTotal(){return total;}
 public String getPaymentMethod(){return paymentMethod;} public String getStatus(){return status;} public LocalDateTime getCreatedAt(){return createdAt;} public String getItems(){return items;}
}