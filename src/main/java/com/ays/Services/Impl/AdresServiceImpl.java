package com.ays.Services.Impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ays.Dto.DtoAdress;
import com.ays.Dto.DtoAdressIU;
import com.ays.Services.IAdressService;
import com.ays.entity.Adress;
import com.ays.repository.AdressRepository;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Service
public class AdresServiceImpl implements IAdressService {

   @Autowired
    private AdressRepository adressRepository;

    @Override
    public DtoAdress saveAdress(DtoAdressIU dtoIU) {
        Adress adres = new Adress();
        BeanUtils.copyProperties(dtoIU, adres);
        Adress saved = adressRepository.save(adres);

        DtoAdress dto = new DtoAdress();
        BeanUtils.copyProperties(saved, dto);
        return dto;
    }

    @Override
    public DtoAdress findById(Long id) {
        Optional<Adress> optional = adressRepository.findById(id);
        if (optional.isPresent()) {
            DtoAdress dto = new DtoAdress();
            BeanUtils.copyProperties(optional.get(), dto);
            return dto;
        }
        return null;
    }

    @Override
    public List<DtoAdress> findByUserId(Long userId) {
        return adressRepository.findByUserId(userId).stream().map(adres -> {
            DtoAdress dto = new DtoAdress();
            BeanUtils.copyProperties(adres, dto);
            dto.setUserId(userId);
            return dto;
        }).collect(Collectors.toList());
    }
}