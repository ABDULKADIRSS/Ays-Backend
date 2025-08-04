package com.ays.Services.Impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.ays.Dto.DtoCategory;
import com.ays.Services.ICategoryService;
import com.ays.entity.Category;
import com.ays.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements ICategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public DtoCategory findById(Long id) {
        Optional<Category> optional = categoryRepository.findById(id);
        if (optional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Kategori bulunamadı.");
        }

        Category category = optional.get();
        DtoCategory dto = new DtoCategory();
        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }

    @Override
    public List<DtoCategory> findAll() {
        return categoryRepository.findAll().stream().map(category -> {
            DtoCategory dto = new DtoCategory();
            dto.setId(category.getId());
            dto.setName(category.getName());
            return dto;
        }).collect(Collectors.toList());
    }
}
