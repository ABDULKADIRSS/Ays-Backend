package com.ays.Dto;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoProduct {

private String name;


    private BigDecimal fiyat;
    
   
    private int stock;

   
    private boolean isActive;

    private Long categoryId;


}
