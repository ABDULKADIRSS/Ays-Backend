package com.ays.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ays.Dto.DtoAdress;
import com.ays.Dto.DtoAdressIU;
import com.ays.Services.IAdressService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/rest/api/ays/adress")
public class AdressController {

    @Autowired
    private IAdressService adressService;


     @PostMapping("/save")
    public ResponseEntity<DtoAdress> saveAdress(@RequestBody DtoAdressIU dtoAdressIU) {
        DtoAdress dto = adressService.saveAdress(dtoAdressIU);
        if (dto == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(dto);
    }
    
    @GetMapping("/getAdress/{id}")
    public ResponseEntity<DtoAdress> getAdressById(@PathVariable Long id) {
        DtoAdress dto = adressService.findById(id);
        if (dto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<DtoAdress>> getAdressesByUserId(@PathVariable Long userId) {
        List<DtoAdress> adresses = adressService.findByUserId(userId);
        return ResponseEntity.ok(adresses);
    }
}
