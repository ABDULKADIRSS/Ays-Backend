package com.ays.Services;

import java.util.List;

import org.springframework.data.domain.jaxb.SpringDataJaxb.OrderDto;

import com.ays.Dto.DtoOrder;
import com.ays.Dto.DtoOrderIU;

public interface IOrderService {

DtoOrder findById(Long id);
    List<DtoOrder> findByUserId(Long userId);
    DtoOrder save(DtoOrder dtoOrder);
    void deleteById(Long id);
}
