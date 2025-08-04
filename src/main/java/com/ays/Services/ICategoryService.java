package com.ays.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ays.Dto.DtoCategory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public interface ICategoryService {

    DtoCategory findById(Long id);
    List<DtoCategory> findAll();
    




}
