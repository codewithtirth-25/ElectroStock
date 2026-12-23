package com.electrostock.controller;
import com.electrostock.model.Supplier;import com.electrostock.repo.SupplierRepository;
import org.springframework.security.access.prepost.PreAuthorize;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api/suppliers")
public class SupplierController{
 private final SupplierRepository repo;public SupplierController(SupplierRepository r){repo=r;}
 @GetMapping public List<Supplier> all(){return repo.findAll();}
 @PostMapping @PreAuthorize("hasRole('OWNER')") public Supplier create(@RequestBody Supplier s){return repo.save(s);}
 @DeleteMapping("/{id}") @PreAuthorize("hasRole('OWNER')") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
