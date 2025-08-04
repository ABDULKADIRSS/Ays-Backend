package com.ays.Services;

import java.util.List;

import com.ays.Dto.DtoProduct;

public interface IProductService {



   DtoProduct findById(Long id);
    List<DtoProduct> findAll();
    List<DtoProduct> findByCategoryId(Long categoryId);

    
}
