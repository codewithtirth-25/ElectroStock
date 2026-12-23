package com.electrostock.controller;

import com.electrostock.model.Product;
import com.electrostock.repo.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Map;

@RestController @RequestMapping("/api/products")
public class ProductController {
 private final ProductRepository repo;
 public ProductController(ProductRepository r){repo=r;}
 @GetMapping public List<Product> all(){return repo.findAll();}
 @GetMapping("/{id}") public Product one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @PostMapping @PreAuthorize("hasRole('OWNER')") public Product create(@Valid @RequestBody Product p){return repo.save(p);}
 @PutMapping("/{id}") @PreAuthorize("hasRole('OWNER')") public Product update(@PathVariable Long id,@RequestBody Product p){
  Product old=one(id); return saveUpdate(old,p);
 }
 private Product saveUpdate(Product old,Product p){
  old.setName(p.getName());old.setBrand(p.getBrand());old.setCategory(p.getCategory());old.setPrice(p.getPrice());
  old.setShopQuantity(p.getShopQuantity());old.setGodownQuantity(p.getGodownQuantity());old.setSupplier(p.getSupplier());
  old.setSupplierOriginLocation(p.getSupplierOriginLocation());old.setBillingDate(p.getBillingDate());old.setStockArrivedDate(p.getStockArrivedDate());
  old.setWarranty(p.getWarranty());old.setGuarantee(p.getGuarantee());old.setImageUrl(p.getImageUrl());return repo.save(old);
 }
 @DeleteMapping("/{id}") @PreAuthorize("hasRole('OWNER')") public void delete(@PathVariable Long id){repo.delete(one(id));}
 @GetMapping("/summary") public Map<String,Object> summary(){List<Product> ps=repo.findAll();return Map.of("productCount",ps.size(),"totalUnits",repo.totalUnits());}
}
