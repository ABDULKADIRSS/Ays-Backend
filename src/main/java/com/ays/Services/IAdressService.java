package com.ays.Services;

import java.util.List;

import com.ays.Dto.DtoAdress;
import com.ays.Dto.DtoAdressIU;

public interface IAdressService {


    DtoAdress saveAdress(DtoAdressIU dtoAdressIU);

    DtoAdress findById(Long id);

    List<DtoAdress> findByUserId(Long userId);

     

}
