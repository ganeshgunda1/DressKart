package com.dresskart.model;
import jakarta.persistence.*;
@Entity
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name; @Column(length=1000) private String description; private double price;
 private String category; private String imageUrl; private int stock;
 public Product(){} public Product(String n,String d,double p,String c,String img,int s){name=n;description=d;price=p;category=c;imageUrl=img;stock=s;}
 public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;}
 public double getPrice(){return price;} public String getCategory(){return category;} public String getImageUrl(){return imageUrl;} public int getStock(){return stock;}
}