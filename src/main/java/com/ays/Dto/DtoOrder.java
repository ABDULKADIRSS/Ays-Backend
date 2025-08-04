package com.ays.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoOrder {
    private Long userId;
    private Long addressId;
    private List<DtoOrderItem> items = new ArrayList<>();
    
    
    
}
