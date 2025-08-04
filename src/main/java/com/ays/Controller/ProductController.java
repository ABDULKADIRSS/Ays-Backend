package com.ays.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ays.Dto.DtoProduct;
import com.ays.Dto.DtoProductIU;
import com.ays.Services.Impl.ProductServiceImpl;

@RestController
@RequestMapping("/rest/api/ays/product")
public class ProductController {

   
    @Autowired
    private ProductServiceImpl productServiceImpl;

    

    @GetMapping("/FindProduct/{id}")
    public ResponseEntity<DtoProduct> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productServiceImpl.findById(id));
    }

    @GetMapping("/AllProducts")
    public ResponseEntity<List<DtoProduct>> getAllProducts() {
        return ResponseEntity.ok(productServiceImpl.findAll());
    }

    
    

   
}
