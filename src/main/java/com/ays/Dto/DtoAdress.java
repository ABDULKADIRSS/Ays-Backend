package com.ays.Dto;
 

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoAdress {

  private Long userId;

   private String City;
   
   private String street;
  
   private String district;
   
   private String title;




}
