package com.ays.Services.Impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ays.Dto.DtoProduct;
import com.ays.Services.IProductService;
import com.ays.entity.Product;
import com.ays.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Service
public class ProductServiceImpl implements IProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public DtoProduct findById(Long id) {
  
        Optional<Product> optional = productRepository.findById(id);
        if(optional.isEmpty()){
            return null;
        }
     
        DtoProduct dto = new DtoProduct();

      BeanUtils.copyProperties(optional.get(), dto);
      
        return dto;

        
    }

    @Override
    public List<DtoProduct> findAll() {
        return productRepository.findAll().stream().map(product -> {
            DtoProduct dto = new DtoProduct();
            BeanUtils.copyProperties(product, dto);
            dto.setCategoryId(product.getCategory().getId());
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public List<DtoProduct> findByCategoryId(Long categoryId) {
         return productRepository.findByCategoryId(categoryId).stream().map(product -> {
            DtoProduct dto = new DtoProduct();
            BeanUtils.copyProperties(product, dto);
            dto.setCategoryId(product.getCategory().getId());
            return dto;
        }).collect(Collectors.toList());
    }











}
