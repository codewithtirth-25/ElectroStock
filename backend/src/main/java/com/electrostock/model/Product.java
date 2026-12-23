package com.electrostock.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 private String brand;
 @Column(nullable=false) private String category;
 @Column(nullable=false, precision=12, scale=2) private BigDecimal price;
 private Integer shopQuantity=0;
 private Integer godownQuantity=0;
 private String supplier;
 private String supplierOriginLocation;
 private LocalDate billingDate;
 private LocalDate stockArrivedDate;
 private String warranty;
 private String guarantee;
 private String imageUrl;
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getBrand(){return brand;} public void setBrand(String v){brand=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public Integer getShopQuantity(){return shopQuantity;} public void setShopQuantity(Integer v){shopQuantity=v;}
 public Integer getGodownQuantity(){return godownQuantity;} public void setGodownQuantity(Integer v){godownQuantity=v;}
 public String getSupplier(){return supplier;} public void setSupplier(String v){supplier=v;}
 public String getSupplierOriginLocation(){return supplierOriginLocation;} public void setSupplierOriginLocation(String v){supplierOriginLocation=v;}
 public LocalDate getBillingDate(){return billingDate;} public void setBillingDate(LocalDate v){billingDate=v;}
 public LocalDate getStockArrivedDate(){return stockArrivedDate;} public void setStockArrivedDate(LocalDate v){stockArrivedDate=v;}
 public String getWarranty(){return warranty;} public void setWarranty(String v){warranty=v;}
 public String getGuarantee(){return guarantee;} public void setGuarantee(String v){guarantee=v;}
 public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
}
