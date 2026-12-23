package com.electrostock.model;

import jakarta.persistence.*;
@Entity
public class Supplier {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String phone;
 private String originLocation;
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getOriginLocation(){return originLocation;} public void setOriginLocation(String v){originLocation=v;}
}
